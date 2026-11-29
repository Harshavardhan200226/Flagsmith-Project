package com.normal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class FlagsmithProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(FlagsmithProjectApplication.class, args);
    }

    // Adds sample products the first time the app runs
    @Bean
    CommandLineRunner seed(JdbcTemplate db) {
        return args -> {
            Integer count = db.queryForObject("SELECT COUNT(*) FROM products", Integer.class);
            if (count != null && count > 0) return;
            Object[][] items = {
                {"Everyday Cotton Tee", "Clothes", 19.99, "Soft 100% cotton crew-neck tee.", "👕", "S,M,L,XL", 50},
                {"Slim Fit Denim Jeans", "Clothes", 49.9, "Stretch denim with a tapered leg.", "👖", "28,30,32,34", 30},
                {"Hooded Fleece Jacket", "Clothes", 69.0, "Warm fleece lining, zip front.", "🧥", "S,M,L,XL", 20},
                {"Summer Midi Dress", "Clothes", 44.5, "Light, breathable and easy to wear.", "👗", "S,M,L", 25},
                {"Road Running Shoes", "Footwear", 79.0, "Cushioned sole for daily runs.", "👟", "7,8,9,10,11", 40},
                {"Leather Chelsea Boots", "Footwear", 109.0, "Full-grain leather, elastic side panels.", "🥾", "7,8,9,10,11", 15},
                {"Beach Slides", "Footwear", 15.5, "Quick-dry, non-slip footbed.", "🩴", "6,7,8,9,10", 60},
                {"Insulated Steel Bottle", "Essentials", 24.0, "Keeps drinks cold 24h, hot 12h.", "🍶", "One size", 80},
                {"Canvas Backpack", "Essentials", 54.0, "22L with a padded laptop sleeve.", "🎒", "One size", 35},
                {"Polarised Sunglasses", "Essentials", 29.0, "UV400 lenses, lightweight frame.", "🕶️", "One size", 45},
                {"Compact Umbrella", "Essentials", 16.0, "Wind-resistant, folds into a bag.", "☂️", "One size", 70},
                {"Wireless Earbuds", "Essentials", 59.0, "24-hour battery with charging case.", "🎧", "One size", 28}
            };
            for (Object[] i : items)
                db.update("INSERT INTO products (name,category,price,description,emoji,sizes,stock) VALUES (?,?,?,?,?,?,?)", i);
        };
    }
}