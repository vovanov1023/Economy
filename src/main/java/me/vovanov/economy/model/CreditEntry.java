package me.vovanov.economy.model;

import java.util.UUID;

public class CreditEntry {
    int originalPrincipal;
    int amount;
    final double interestRate;
    final long deadline;
    final UUID id;

    public CreditEntry(int originalPrincipal, int amount, double interestRate, long deadline) {
        this.originalPrincipal = originalPrincipal;
        this.amount = amount;
        this.interestRate = interestRate;
        this.deadline = deadline;
        this.id = UUID.randomUUID();
    }

    public CreditEntry(UUID id, int originalAmount, int amount, double interestRate, long deadline) {
        this.originalPrincipal = originalAmount;
        this.amount = amount;
        this.interestRate = interestRate;
        this.deadline = deadline;
        this.id = id;
    }

    public void applyInterest() {
        this.amount += (int) Math.round(this.amount*interestRate);
    }

    public boolean isOverdue() {
        return deadline < System.currentTimeMillis();
    }

    public void withdraw(int toWithdraw) {
        this.amount -= toWithdraw;
    }

    public int getOriginalPrincipal() {
        return this.originalPrincipal;
    }

    public int getAmount() {
        return this.amount;
    }

    public long getDeadline() {
        return this.deadline;
    }

    public UUID getId() {
        return this.id;
    }

    public double getInterestRate() {
        return this.interestRate;
    }
}
