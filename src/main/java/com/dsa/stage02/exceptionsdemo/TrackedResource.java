package com.dsa.stage02.exceptionsdemo;

public class TrackedResource implements AutoCloseable {
    private boolean used;
    private boolean closed;

    public void use() {
        if (closed) {
            throw new IllegalStateException("Resource is already closed");
        }
        used = true;
    }

    public boolean isUsed() {
        return used;
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        closed = true;
    }
}
