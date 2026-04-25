package org.example.java_web_ss15_bai1.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", "dudtrotnp");
        config.put("api_key", "881334265216115");
        config.put("api_secret", "SQxk7JNo0BZyF26LXGOvzPxU0oI");

        return new Cloudinary(config);
    }
}