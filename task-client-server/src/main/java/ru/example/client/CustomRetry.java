package ru.example.client;

import feign.RetryableException;
import feign.Retryer;

public class CustomRetry implements Retryer {
    private int attempt = 1;
    private final int maxAttempts;
    private long interval;
    private final long maxInterval;

    public CustomRetry() {
        this(100, 5000, 4);
    }
    public CustomRetry(long interval, long maxInterval, int maxAttempts) {
        this.interval = interval;
        this.maxInterval = maxInterval;
        this.maxAttempts = maxAttempts;
    }

    @Override
    public void continueOrPropagate(RetryableException e) {
        if (attempt++ >= maxAttempts) throw e;
        try {
            System.out.println("*******************");
            e.printStackTrace();
            Thread.sleep(interval);
        } catch (InterruptedException ignored) {}
        interval = Math.min(interval * 2, maxInterval);
    }

    @Override
    public Retryer clone() {
        return new CustomRetry(interval, maxInterval, maxAttempts);
    }
}
