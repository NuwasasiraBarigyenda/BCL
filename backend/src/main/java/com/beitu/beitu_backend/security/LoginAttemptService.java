package com.beitu.beitu_backend.security;

import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Brute-force protection: 5 wrong passwords lock the account for 15 minutes (in memory, per username). */
@Service
public class LoginAttemptService {
    private static final int MAX_FAILS = 5;
    private static final long LOCK_MS = 15 * 60 * 1000L;
    private static final int MAX_TRACKED = 10_000;

    private static final class Entry { int fails; long lockedUntil; }
    private final Map<String, Entry> entries = new ConcurrentHashMap<>();

    private static String key(String u) {
        if (u == null) return "";
        String k = u.strip().toLowerCase(Locale.ROOT);
        return k.length() > 60 ? k.substring(0, 60) : k;
    }

    public boolean isLocked(String username) {
        Entry e = entries.get(key(username));
        return e != null && e.lockedUntil > System.currentTimeMillis();
    }

    public void failed(String username) {
        if (entries.size() > MAX_TRACKED) {
            long now = System.currentTimeMillis();
            entries.values().removeIf(e -> e.lockedUntil < now);
        }
        Entry e = entries.computeIfAbsent(key(username), k -> new Entry());
        synchronized (e) {
            if (++e.fails >= MAX_FAILS) { e.lockedUntil = System.currentTimeMillis() + LOCK_MS; e.fails = 0; }
        }
    }

    public void reset(String username) { entries.remove(key(username)); }
}
