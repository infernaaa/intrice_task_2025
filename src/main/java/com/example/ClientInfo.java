package com.example;

import java.util.UUID;

public class ClientInfo {
    private UUID uuid;
    private double coins;

    public ClientInfo() {
        uuid = UUID.randomUUID();
    }

    public UUID getUuid() {
        return uuid;
    }

    public double getCoins() {
        return coins;
    }

    public void setCoins(double coins) {
        this.coins = coins;
    }
}
