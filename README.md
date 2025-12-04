# BiteBoost

Marketing co-pilot backend for local restaurants. The API produces local SEO plans, presence scans, and competitor keyword ideas so small teams can show up for searches like "best ramen near me" without knowing marketing.

## Stack
- Java 17
- Spring Boot 3 (Web + Validation)
- Maven

## Running locally
```bash
mvn spring-boot:run
```
The app starts on `http://localhost:8080`.

## Key endpoints
- `POST /api/seo/boost` – generate a local SEO plan, Google Business Profile fixes, and weekly keyword/post ideas.
- `POST /api/presence/scan` – check Google/Yelp/Apple Maps listings for missing basics and quick fixes.
- `POST /api/competitors/keywords` – surface competitor keywords and gaps the restaurant should cover.
- `POST /api/social/options` – generate caption options, hashtag sets, and special-event variants for posting everywhere.
- `POST /api/social/publish` – queue a selected caption/hashtags to Instagram/Facebook/TikTok/GBP/Yelp (and WeChat for Chinese cuisine).
- `GET /api/restaurant/{id}/config` – fetch storefront-ready content, menu, and theme tokens.
- `PUT /api/restaurant/{id}/content` – update hero/about/location content.
- `PUT /api/restaurant/{id}/menu` – update menu categories/items.
- `PUT /api/restaurant/{id}/theme` – update theme tokens (colors, radii, shadows).
- `PUT /api/restaurant/{id}/config` – update all content/menu/theme in one call.
- `POST /api/restaurant/{id}/menu/upload` – upload a menu PDF (currently mocked extraction).
- `GET /api/restaurant/{id}/menu/upload/{jobId}` – poll the draft extracted menu.

API spec: `docs/api.yaml`.

## Example payloads
### Local SEO booster
```json
{
  "restaurant": {
    "name": "Lantern Ramen",
    "cuisineType": "Japanese",
    "city": "Middleton",
    "neighborhood": "Downtown",
    "description": "Broth-focused ramen shop with small plates.",
    "phone": "555-123-4444",
    "address": "22 Main St, Middleton",
    "website": "https://lanternramen.com",
    "menuItems": ["Tonkotsu ramen", "Spicy miso ramen", "Crispy gyoza"],
    "categories": ["Noodle house"]
  }
}
```

### Presence scan
```json
{
  "restaurant": {
    "name": "Golden Wok",
    "cuisineType": "Chinese",
    "city": "Middleton",
    "phone": "555-333-1212",
    "address": "101 Oak Ave"
  },
  "listings": [
    { "platform": "Google", "url": "https://maps...", "hasHours": true, "hasPhone": true, "hasAddress": true, "hasMenu": false, "hasPhotos": false, "verified": false },
    { "platform": "Yelp", "url": "https://yelp...", "hasHours": false, "hasPhone": true, "hasAddress": true, "hasMenu": true, "hasPhotos": true, "verified": true }
  ]
}
```

### Competitor keyword scan
```json
{
  "restaurant": {
    "name": "Spice Garden",
    "cuisineType": "Thai",
    "city": "Middleton",
    "menuItems": ["Pad thai", "Green curry"]
  },
  "competitors": [
    { "name": "Bangkok House", "city": "Middleton", "cuisineType": "Thai", "keywords": ["late night thai", "pad see ew"], "menuItems": ["Pad see ew"] }
  ]
}
```

### Social post options
```json
{
  "restaurant": {
    "name": "Golden Wok",
    "cuisineType": "Chinese",
    "city": "Middleton",
    "neighborhood": "Downtown",
    "menuItems": ["Shanghai wonton", "Beef chow fun"]
  },
  "baseText": "New lunch special",
  "eventType": "Lunar New Year"
}
```

### Publish selection
```json
{
  "restaurant": { "name": "Golden Wok", "cuisineType": "Chinese", "city": "Middleton" },
  "caption": "New lunch special at Golden Wok — Chinese crafted fresh in Middleton.",
  "hashtags": ["#downtown", "#middleton", "#chinesefood"],
  "platforms": ["Instagram", "Facebook", "WeChat Channels"],
  "photoUrl": "https://example.com/lunch.jpg"
}
```

## Notes
- Responses are deterministic and heuristic-based; they don't call external services.
- Add more cuisine/category mappings in `SeoPlanService` as you expand coverage.
