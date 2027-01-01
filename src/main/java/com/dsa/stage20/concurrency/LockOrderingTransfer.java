package com.dsa.stage20.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public final class LockOrderingTransfer {

    private LockOrderingTransfer() {
    }

    public static final class Account {
        private final int id;
        private final ReentrantLock lock = new ReentrantLock();
        private long balance;

        public Account(int id, long initialBalance) {
            if (initialBalance < 0) {
                throw new IllegalArgumentException("initialBalance must be non-negative");
            }
            this.id = id;
            this.balance = initialBalance;
        }

        public int id() {
            return id;
        }

        public long balance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }

        private void debit(long amount) {
            balance -= amount;
        }

        private void credit(long amount) {
            balance += amount;
        }
    }

    public static void transfer(Account from, Account to, long amount) {
        if (from == null || to == null) {
            throw new NullPointerException("accounts must not be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (from.id() == to.id()) {
            return;
        }
        Account first = from.id() < to.id() ? from : to;
        Account second = from.id() < to.id() ? to : from;
        first.lock.lock();
        second.lock.lock();
        try {
            if (from.balance < amount) {
                throw new IllegalStateException("insufficient funds in account " + from.id());
            }
            from.debit(amount);
            to.credit(amount);
        } finally {
            second.lock.unlock();
            first.lock.unlock();
        }
    }
}
