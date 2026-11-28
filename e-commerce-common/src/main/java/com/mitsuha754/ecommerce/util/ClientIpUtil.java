package com.mitsuha754.ecommerce.util;

import jakarta.servlet.http.HttpServletRequest;

public class ClientIpUtil {
    public static String getRealIp(HttpServletRequest request) {
        String xff = request.getHeader("X-Forwarded-For");
        if (xff != null && !xff.isBlank()) {
            return xff.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
