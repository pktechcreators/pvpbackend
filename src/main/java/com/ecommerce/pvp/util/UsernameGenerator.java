package com.ecommerce.pvp.util;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
public class UsernameGenerator {
    private static final String ALPHANUM = "abcdefghijklmnopqrstuvwxyz0123456789";
    private final SecureRandom random = new SecureRandom();

    private String randomPrefix(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(ALPHANUM.charAt(random.nextInt(ALPHANUM.length())));
        }
        return sb.toString();
    }

    /**
     * Generates a stable Zepto-style username.
     * Example: "zp4f23", "a9gk12", etc.
     */
    public String generateForUserId(Long userId) {
        String prefix = randomPrefix(4);  // you can increase to 5 or 6 if needed
        return prefix + userId;
    }

}
