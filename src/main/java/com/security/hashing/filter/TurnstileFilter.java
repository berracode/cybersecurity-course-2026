package com.security.hashing.filter;

import com.security.hashing.service.TurnstileService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

public class TurnstileFilter extends OncePerRequestFilter {

    private final TurnstileService turnstileService;

    public TurnstileFilter(TurnstileService turnstileService) {
        this.turnstileService = turnstileService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        if ("POST".equals(request.getMethod()) && "/login".equals(request.getServletPath())) {
            String token = request.getParameter("cf-turnstile-response");

            if (token == null || !turnstileService.isTokenValid(token)) {
                response.sendRedirect("/login?error=captcha");
                return;
            }
        }
        filterChain.doFilter(request, response);
    }
}

