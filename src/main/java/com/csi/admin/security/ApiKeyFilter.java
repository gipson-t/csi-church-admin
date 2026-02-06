package com.csi.admin.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * API Key Validation Filter
 * Validates X-API-KEY header on all requests
 */
@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    @Value("${api.security.key}")
    private String apiSecurityKey;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String apiKey = request.getHeader("X-API-KEY");

        // Skip API key check for specific utility paths and static resources
        String path = request.getRequestURI();
        if (path.equals("/") ||
                path.equals("/index.html") ||
                path.startsWith("/assets/") ||
                path.startsWith("/static/") ||
                path.endsWith(".js") ||
                path.endsWith(".css") ||
                path.endsWith(".png") ||
                path.endsWith(".svg") ||
                path.startsWith("/api") == false || // Only enforce on /api paths
                path.contains("/h2-console") ||
                path.contains("/api/contact") ||
                path.contains("/favicon.ico")) {
            filterChain.doFilter(request, response);
            return;
        }

        if (apiKey == null || !apiKey.trim().equals(apiSecurityKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"Invalid or missing API key\"}");
            return;
        }

        filterChain.doFilter(request, response);

    }
}
