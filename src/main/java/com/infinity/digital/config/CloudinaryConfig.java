package com.infinity.digital.config;

import com.cloudinary.Cloudinary;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        // Try to load .env from project resources
        Dotenv dotenv = Dotenv.configure()
                .directory("./src/main/resources")
                .ignoreIfMissing()
                .load();

        String cloudName = getEnvValue(dotenv, "CLOUDINARY_NAME");
        String apiKey = getEnvValue(dotenv, "CLOUDINARY_KEY");
        String apiSecret = getEnvValue(dotenv, "CLOUDINARY_SECRET");

        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", cloudName);
        config.put("api_key", apiKey);
        config.put("api_secret", apiSecret);

        return new Cloudinary(config);
    }

    private String getEnvValue(Dotenv dotenv, String key) {
        // Fallback to system env for deployment environments
        String value = System.getenv(key);
        if (value == null || value.isEmpty()) {
            value = dotenv.get(key);
        }
        return value;
    }
}
