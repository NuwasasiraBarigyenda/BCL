package com.beitu.beitu_backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Simple per-IP rate limit for the two endpoints bots like most: login and the public forms. */
public class RateLimitFilter extends OncePerRequestFilter {
    private final Map<String, Deque<Long>> hits = new ConcurrentHashMap<>();

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        int limit = 0; long windowMs = 0;
        if ("POST".equals(req.getMethod())) {
            String path = req.getRequestURI();
            if ("/api/login".equals(path)) { limit = 10; windowMs = 5 * 60_000L; }
            else if ("/api/public/inquiries".equals(path)) { limit = 5; windowMs = 10 * 60_000L; }
        }
        if (limit > 0 && !allow(req.getRequestURI() + "|" + req.getRemoteAddr(), limit, windowMs)) {
            res.setStatus(429);
            res.setContentType("application/json");
            res.getWriter().write("{\"error\":\"Too many requests. Please wait a few minutes and try again.\"}");
            return;
        }
        chain.doFilter(req, res);
    }

    private boolean allow(String key, int limit, long windowMs) {
        long now = System.currentTimeMillis();
        if (hits.size() > 10_000) hits.clear();
        Deque<Long> q = hits.computeIfAbsent(key, k -> new ArrayDeque<>());
        synchronized (q) {
            while (!q.isEmpty() && now - q.peekFirst() > windowMs) q.pollFirst();
            if (q.size() >= limit) return false;
            q.addLast(now);
            return true;
        }
    }
}
