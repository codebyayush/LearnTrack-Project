package com.airtribe.ridewise.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);

    private IdGenerator() {
    }

    public static String nextId() {
        return "RW-" + COUNTER.getAndIncrement();
    }
}
