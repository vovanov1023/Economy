package me.vovanov.economy.model;

import java.util.UUID;

public record CreditOffer(UUID offerId, UUID debtorUUID, UUID bankerUUID, int amount, double interestRate, long deadline) {}
