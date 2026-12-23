package com.vistaworld.trustauth.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalInputSanitizationFilter extends OncePerRequestFilter {

    private static final Pattern DANGEROUS_SCHEME =
            Pattern.compile("(?i)^\\s*(javascript|vbscript|data)\\s*:");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        boolean invalidInput = false;

        // Validate all query parameters
        try {
            for (String[] values : request.getParameterMap().values()) {

                for (String value : values) {

                    if (value == null) {
                        continue;
                    }

                    String sanitizedValue = Jsoup.clean(
                            value,
                            Safelist.none()
                    );

                    if (!value.equals(sanitizedValue)
                            || DANGEROUS_SCHEME.matcher(value).find()
                            || value.chars().anyMatch(
                            c -> c == 0 || (c < 32 && c != '\t')
                    )) {

                        invalidInput = true;
                        break;
                    }
                }

                if (invalidInput) {
                    break;
                }
            }

            // Validate URL path, including encoded content
            if (!invalidInput) {

                String path = request.getRequestURI();

                for (int i = 0; i < 2; i++) {
                    path = URLDecoder.decode(
                            path.replace("+", "%2B"),
                            StandardCharsets.UTF_8
                    );
                }

                String sanitizedPath = Jsoup.clean(
                        path,
                        Safelist.none()
                );

                if (!path.equals(sanitizedPath)
                        || DANGEROUS_SCHEME.matcher(path).find()
                        || path.contains("../")
                        || path.contains("..\\")) {

                    invalidInput = true;
                }
            }

        } catch (IllegalArgumentException e) {
            invalidInput = true;
        }

        if (invalidInput) {
            log.warn("Rejected request containing potentially malicious input: {}",
                    request.getRequestURI());

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid or potentially malicious input"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }
}