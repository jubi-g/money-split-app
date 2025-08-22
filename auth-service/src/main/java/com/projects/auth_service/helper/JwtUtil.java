package com.projects.auth_service.helper;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class JwtUtil {
    private JwtUtil() {}

    public static byte[] decodeKey(String secret) {
        if (secret == null || secret.isBlank()) return new byte[0];
        if (secret.startsWith("base64:")) {
            return Base64.getDecoder().decode(secret.substring(7));
        }
        return secret.getBytes(StandardCharsets.UTF_8);
    }

}
