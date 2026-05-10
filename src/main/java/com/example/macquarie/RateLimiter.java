package com.example.macquarie;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiter {

    private final int maxRequest;
    private final long windowsMillis;

    private final Map< String, Deque<Long>> userRequest = new ConcurrentHashMap<>();

    public RateLimiter(int maxRequest,long  windowsMillis){
        this.maxRequest = maxRequest;
        this.windowsMillis = windowsMillis;
    }

    public boolean allowRequest(String userId){
        long now = System.currentTimeMillis();

        Deque<Long> timestamps   = userRequest.computeIfAbsent(userId,key -> new ArrayDeque<>());
        synchronized (timestamps) {
            //remove all the expired ones
            while (!timestamps.isEmpty() && now - timestamps.peekFirst() > windowsMillis) {
                timestamps.pollFirst();
            }
            //check if maxSize
            if(timestamps.size() < maxRequest){
                timestamps.offer(now);
                return true;
            }
            return false;
        }

    }

    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(5, 60_000);

        String user = "user-1";

        for (int i = 1; i <= 7; i++) {
            System.out.println("Request " + i + ": " + limiter.allowRequest(user));
        }
    }
}
