package com.biteboost.service;

import com.biteboost.model.Highlight;
import com.biteboost.model.MenuCategory;
import com.biteboost.model.MenuItem;
import com.biteboost.model.MenuItemVariant;
import com.biteboost.model.RestaurantConfig;
import com.biteboost.model.RestaurantContent;
import com.biteboost.model.ThemeTokens;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RestaurantConfigService {

    private final Map<String, RestaurantConfig> configs = new ConcurrentHashMap<>();

    @PostConstruct
    public void initDefaults() {
        RestaurantConfig config = new RestaurantConfig();
        config.setContent(defaultContent());
        config.setMenu(defaultMenu());
        config.setTheme(defaultTheme());
        configs.put("default", config);
    }

    public RestaurantConfig getConfig(String restaurantId) {
        return configs.getOrDefault(restaurantId, configs.get("default"));
    }

    public RestaurantConfig updateContent(String restaurantId, RestaurantContent content) {
        RestaurantConfig config = ensureConfig(restaurantId);
        config.setContent(content);
        configs.put(restaurantId, config);
        return config;
    }

    public RestaurantConfig updateMenu(String restaurantId, List<MenuCategory> menu) {
        RestaurantConfig config = ensureConfig(restaurantId);
        config.setMenu(menu);
        configs.put(restaurantId, config);
        return config;
    }

    public RestaurantConfig updateTheme(String restaurantId, ThemeTokens theme) {
        RestaurantConfig config = ensureConfig(restaurantId);
        config.setTheme(theme);
        configs.put(restaurantId, config);
        return config;
    }

    public RestaurantConfig updateConfig(String restaurantId, RestaurantConfig updated) {
        configs.put(restaurantId, updated);
        return updated;
    }

    private RestaurantConfig ensureConfig(String restaurantId) {
        return configs.computeIfAbsent(restaurantId, id -> {
            RestaurantConfig cfg = new RestaurantConfig();
            cfg.setContent(defaultContent());
            cfg.setMenu(defaultMenu());
            cfg.setTheme(defaultTheme());
            return cfg;
        });
    }

    private RestaurantContent defaultContent() {
        RestaurantContent content = new RestaurantContent();
        content.setName("Happy Wok Kitchen");
        content.setTagline("Classic Chinese comfort food, made fresh for your table.");
        content.setDescription("Signature wok-fired flavors, generous portions, and family recipes from our kitchen to you. Order for pickup or delivery and we’ll have it ready when you are.");
        content.setHeroImage("https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=1600&q=80");
        content.setStory("We started as a family stall and have grown into a neighborhood staple. Our chefs wok-fire every dish to order with bright vegetables, house sauces, and handcrafted dumplings. We keep things fast, generous, and delicious.");
        content.setAddress("1125 Main Street, Madison, WI");
        content.setPhone("(608) 555-1234");
        content.setMapLink("https://maps.google.com");
        content.setHours("Open today • 11:00am – 10:00pm");
        content.setBadges(Arrays.asList("Pickup & Delivery", "Order Ahead", "Contactless"));

        Highlight fresh = new Highlight();
        fresh.setLabel("Fresh Daily");
        fresh.setIcon("🥢");

        Highlight family = new Highlight();
        family.setLabel("Family Recipes");
        family.setIcon("🧧");

        Highlight vegan = new Highlight();
        vegan.setLabel("Vegan Options");
        vegan.setIcon("🌱");

        content.setHighlights(Arrays.asList(fresh, family, vegan));
        return content;
    }

    private List<MenuCategory> defaultMenu() {
        List<MenuItemVariant> singleFamily = variants("Single", 15.19, "Family", 19.39);

        MenuItem crab = new MenuItem();
        crab.setId("crab-rangoons");
        crab.setName("Crab Rangoons");
        crab.setDescription("Crispy wontons with creamy crab & scallion filling");
        crab.setPrice(7.5);
        crab.setImage("https://images.unsplash.com/photo-1540189549336-e6e99c3679fe?auto=format&fit=crop&w=900&q=80");
        crab.setPopular(true);

        MenuItem springRoll = new MenuItem();
        springRoll.setId("spring-rolls");
        springRoll.setName("Golden Veggie Spring Rolls");
        springRoll.setDescription("Cabbage, carrot, and glass noodles, sweet chili dip");
        springRoll.setPrice(6.5);
        springRoll.setImage("https://images.unsplash.com/photo-1512058564366-18510be2db19?auto=format&fit=crop&w=900&q=80");
        springRoll.setVegan(true);

        MenuItem dumplings = new MenuItem();
        dumplings.setId("dumplings");
        dumplings.setName("Pan-Seared Dumplings");
        dumplings.setDescription("Pork & chive dumplings with black vinegar and chili crisp");
        dumplings.setPrice(9.5);
        dumplings.setImage("https://images.unsplash.com/photo-1546069901-ba9599a7e63c?auto=format&fit=crop&w=900&q=80");
        dumplings.setSpicy(true);
        dumplings.setPopular(true);

        MenuCategory appetizers = new MenuCategory();
        appetizers.setId("appetizers");
        appetizers.setName("Appetizers");
        appetizers.setItems(Arrays.asList(crab, springRoll, dumplings));

        MenuItem loMein = new MenuItem();
        loMein.setId("lo-mein");
        loMein.setName("House Lo Mein");
        loMein.setDescription("Wok-tossed egg noodles, snow peas, carrots, soy shallot sauce");
        loMein.setPrice(12.5);
        loMein.setImage("https://images.unsplash.com/photo-1540189549336-e6e99c3679fe?auto=format&fit=crop&w=900&q=80");
        loMein.setPopular(true);

        MenuItem danDan = new MenuItem();
        danDan.setId("dan-dan");
        danDan.setName("Dan Dan Noodles");
        danDan.setDescription("Sichuan peppercorn, chili oil, minced pork, mustard greens");
        danDan.setPrice(13.5);
        danDan.setImage("https://images.unsplash.com/photo-1525755662778-989d0524087e?auto=format&fit=crop&w=900&q=80");
        danDan.setSpicy(true);

        MenuCategory noodles = new MenuCategory();
        noodles.setId("noodles");
        noodles.setName("Noodles");
        noodles.setItems(Arrays.asList(loMein, danDan));

        MenuItem orangeChicken = new MenuItem();
        orangeChicken.setId("orange-chicken");
        orangeChicken.setName("Orange Peel Chicken");
        orangeChicken.setDescription("Crispy chicken tossed in citrus glaze, charred orange");
        orangeChicken.setPrice(14.5);
        orangeChicken.setImage("https://images.unsplash.com/photo-1604908177035-0ac1c9bb646e?auto=format&fit=crop&w=900&q=80");
        orangeChicken.setPopular(true);
        orangeChicken.setVariants(singleFamily);

        MenuItem tofuBroccoli = new MenuItem();
        tofuBroccoli.setId("tofu-broccoli");
        tofuBroccoli.setName("Garlic Tofu & Broccoli");
        tofuBroccoli.setDescription("Seared tofu, wok greens, roasted garlic soy");
        tofuBroccoli.setPrice(12.5);
        tofuBroccoli.setImage("https://images.unsplash.com/photo-1585238341986-38f98f1e57c1?auto=format&fit=crop&w=900&q=80");
        tofuBroccoli.setVegan(true);
        tofuBroccoli.setVariants(singleFamily);

        MenuCategory mains = new MenuCategory();
        mains.setId("rice");
        mains.setName("Rice & Mains");
        mains.setItems(Arrays.asList(orangeChicken, tofuBroccoli));

        return Arrays.asList(appetizers, noodles, mains);
    }

    private List<MenuItemVariant> variants(String label1, double price1, String label2, double price2) {
        MenuItemVariant v1 = new MenuItemVariant();
        v1.setLabel(label1);
        v1.setPrice(price1);

        MenuItemVariant v2 = new MenuItemVariant();
        v2.setLabel(label2);
        v2.setPrice(price2);

        return Arrays.asList(v1, v2).stream().collect(Collectors.toList());
    }

    private ThemeTokens defaultTheme() {
        ThemeTokens theme = new ThemeTokens();
        theme.setName("Warm Modern");
        theme.setBrand("#234c48");
        theme.setAccent("#f7a325");
        theme.setBackground("#f7f3eb");
        theme.setSurface("#ffffff");
        theme.setSurfaceMuted("#f0e8dc");
        theme.setText("#1f2628");
        theme.setMuted("#4f5b60");
        theme.setRadius(18);
        theme.setShadow("0 18px 50px rgba(23,42,37,0.16)");
        theme.setHeroOverlay("linear-gradient(120deg, rgba(35,76,72,0.78), rgba(23,24,20,0.45))");
        return theme;
    }
}
