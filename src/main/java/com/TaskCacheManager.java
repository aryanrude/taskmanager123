package com;


import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class TaskCacheManager {
    private static final ConcurrentHashMap<Integer, CacheEntry> cache = new ConcurrentHashMap<>();
    private static final long EXPIRY_MINUTES = 2;

    public static List<Task> getTasks(int userId) {
        CacheEntry entry = cache.get(userId);
        if (entry != null && System.currentTimeMillis() < entry.getExpiryTime()) {
            return entry.getTasks();
        }
        // Invalidate expired cache
        if (entry != null) {
            cache.remove(userId);
        }
        return null;
    }

    public static void putTasks(int userId, List<Task> tasks) {
        long expiryTime = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(EXPIRY_MINUTES);
        cache.put(userId, new CacheEntry(tasks, expiryTime));
    }

    public static void invalidateCache(int userId) {
        cache.remove(userId);
    }

    private static class CacheEntry {
        private final List<Task> tasks;
        private final long expiryTime;

        public CacheEntry(List<Task> tasks, long expiryTime) {
            this.tasks = tasks;
            this.expiryTime = expiryTime;
        }

        public List<Task> getTasks() { return tasks; }
        public long getExpiryTime() { return expiryTime; }
    }
}