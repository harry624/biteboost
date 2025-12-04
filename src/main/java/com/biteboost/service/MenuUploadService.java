package com.biteboost.service;

import com.biteboost.model.ExtractedMenuDraft;
import com.biteboost.model.MenuCategory;
import com.biteboost.model.MenuItem;
import com.biteboost.model.MenuItemVariant;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class MenuUploadService {

    private final Map<String, ExtractedMenuDraft> drafts = new ConcurrentHashMap<>();

    public ExtractedMenuDraft upload(String restaurantId, MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("Empty file");
        }
        ExtractedMenuDraft draft = new ExtractedMenuDraft();
        draft.setJobId(UUID.randomUUID().toString());

        ITesseract tess = buildTesseract();
        try {
            List<String> lines = extractTextWithTess4J(file.getBytes(), tess);
            List<MenuCategory> categories = toMenu(lines);
            draft.setCategories(categories);
            draft.setStatus("completed");
            draft.setMessage("OCR completed");
            draft.setEngine("tess4j");
        } catch (UnsatisfiedLinkError | NoClassDefFoundError linkError) {
            // Native library missing; try CLI fallback
            try {
                List<String> lines = extractTextWithCli(file.getBytes());
                List<MenuCategory> categories = toMenu(lines);
                draft.setCategories(categories);
                draft.setStatus("completed");
                draft.setMessage("OCR completed (CLI fallback).");
                draft.setEngine("tesseract-cli");
            } catch (Exception cliEx) {
                draft.setStatus("error");
                draft.setMessage("Tesseract native library not found and CLI fallback failed: " + cliEx.getMessage());
                draft.setCategories(Collections.emptyList());
                draft.setEngine("tess4j");
            }
        } catch (TesseractException tex) {
            draft.setStatus("error");
            draft.setMessage("Tesseract OCR failed: " + tex.getMessage());
            draft.setCategories(Collections.emptyList());
            draft.setEngine("tess4j");
        }
        drafts.put(key(restaurantId, draft.getJobId()), draft);
        return draft;
    }

    public ExtractedMenuDraft getDraft(String restaurantId, String jobId) {
        return drafts.get(key(restaurantId, jobId));
    }

    private String key(String restaurantId, String jobId) {
        return restaurantId + ":" + jobId;
    }

    private ITesseract buildTesseract() {
        Tesseract tesseract = new Tesseract();
        // Try environment override; otherwise rely on system install/default path
        String datapath = System.getenv("TESSDATA_PREFIX");
        if (datapath != null && !datapath.isBlank()) {
            tesseract.setDatapath(datapath);
        }
        tesseract.setLanguage("eng");
        tesseract.setTessVariable("preserve_interword_spaces", "1");
        return tesseract;
    }

    private List<String> extractTextWithTess4J(byte[] pdfBytes, ITesseract tesseract) throws IOException, TesseractException {
        try (PDDocument document = PDDocument.load(new ByteArrayInputStream(pdfBytes))) {
            PDFRenderer renderer = new PDFRenderer(document);
            List<String> lines = new ArrayList<>();
            for (int page = 0; page < document.getNumberOfPages(); page++) {
                BufferedImage image = renderer.renderImageWithDPI(page, 300);
                File tempImage = File.createTempFile("menu_page_" + page, ".png");
                ImageIO.write(image, "png", tempImage);
                String text = tesseract.doOCR(tempImage);
                lines.addAll(text.lines()
                        .map(String::trim)
                        .filter(line -> !line.isEmpty())
                        .collect(Collectors.toList()));
                Files.deleteIfExists(tempImage.toPath());
            }
            return lines;
        }
    }

    private List<String> extractTextWithCli(byte[] pdfBytes) throws IOException, InterruptedException {
        try (PDDocument document = PDDocument.load(new ByteArrayInputStream(pdfBytes))) {
            PDFRenderer renderer = new PDFRenderer(document);
            List<String> lines = new ArrayList<>();
            for (int page = 0; page < document.getNumberOfPages(); page++) {
                BufferedImage image = renderer.renderImageWithDPI(page, 300);
                File tempImage = File.createTempFile("menu_page_" + page, ".png");
                ImageIO.write(image, "png", tempImage);
                Process process = new ProcessBuilder("tesseract", tempImage.getAbsolutePath(), "stdout")
                        .redirectErrorStream(true)
                        .start();
                String text = new String(process.getInputStream().readAllBytes());
                int exit = process.waitFor();
                Files.deleteIfExists(tempImage.toPath());
                if (exit != 0) {
                    throw new IOException("tesseract CLI exit code " + exit);
                }
                lines.addAll(text.lines()
                        .map(String::trim)
                        .filter(line -> !line.isEmpty())
                        .collect(Collectors.toList()));
            }
            return lines;
        }
    }

    private List<MenuCategory> toMenu(List<String> lines) {
        List<MenuItem> items = new ArrayList<>();
        List<MenuCategory> categories = new ArrayList<>();
        Pattern pricePattern = Pattern.compile("(\\d+\\.\\d{2})");
        MenuCategory currentCategory = null;
        int counter = 0;
        for (String line : lines) {
            // Detect headings: all caps, no price
            Matcher priceCheck = pricePattern.matcher(line);
            boolean hasPrice = priceCheck.find();
            if (!hasPrice && isHeading(line)) {
                currentCategory = new MenuCategory();
                currentCategory.setId(slug(line));
                currentCategory.setName(line.trim());
                currentCategory.setItems(new ArrayList<>());
                categories.add(currentCategory);
                continue;
            }

            Matcher m = pricePattern.matcher(line);
            List<Double> prices = new ArrayList<>();
            while (m.find()) {
                prices.add(Double.parseDouble(m.group(1)));
            }

            if (!prices.isEmpty()) {
                String name = line.substring(0, line.indexOf(prices.get(0).toString().split("\\.")[0])).trim();
                if (name.isEmpty()) {
                    name = "Item " + (++counter);
                }
                MenuItem item = new MenuItem();
                item.setId(slug(name + "-" + counter));
                item.setName(name);
                item.setDescription("");
                item.setPrice(prices.get(0));
                if (prices.size() > 1) {
                    item.setVariants(buildVariants(prices));
                }

                if (currentCategory == null) {
                    currentCategory = new MenuCategory();
                    currentCategory.setId("imported");
                    currentCategory.setName("Imported Menu");
                    currentCategory.setItems(new ArrayList<>());
                    categories.add(currentCategory);
                }
                currentCategory.getItems().add(item);
            }
        }

        if (categories.isEmpty()) {
            MenuCategory fallback = new MenuCategory();
            fallback.setId("imported");
            fallback.setName("Imported Menu");
            fallback.setItems(items);
            categories.add(fallback);
        }
        return categories;
    }

    private String slug(String value) {
        return value.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }

    private boolean isHeading(String line) {
        String trimmed = line.trim();
        return trimmed.length() >= 3 && trimmed.equals(trimmed.toUpperCase());
    }

    private List<MenuItemVariant> buildVariants(List<Double> prices) {
        List<MenuItemVariant> variants = new ArrayList<>();
        String[] labels = {"Single", "Family", "Option 3", "Option 4"};
        for (int i = 0; i < prices.size(); i++) {
            MenuItemVariant v = new MenuItemVariant();
            v.setLabel(i < labels.length ? labels[i] : "Option " + (i + 1));
            v.setPrice(prices.get(i));
            variants.add(v);
        }
        return variants;
    }
}
