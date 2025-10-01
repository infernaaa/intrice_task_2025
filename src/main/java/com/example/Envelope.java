package com.example;

public class Envelope {
    private String uuidClient;
    private String coins;
    private Actions action;

    public Envelope(String uuidClient, String coins, Actions action) {
        this.uuidClient = uuidClient;
        this.coins = coins;
        this.action = action;
    }

    public Envelope(String uuidClient, String coins) {
        this.uuidClient = uuidClient;
        this.coins = coins;
        action = Actions.NONE;
    }

    public Envelope(String uuidClient, Actions action) {
        this.uuidClient = uuidClient;
        coins = null;
        this.action = action;

    }

    public String getUuidClient() {
        return this.uuidClient;
    }

    public void setUuidClient(String uuidClient) {
        uuidClient = uuidClient;
    }

    public Actions getAction() {
        return this.action;
    }

    public void setAction(Actions action) {
        this.action = action;
    }

    public String getCoins() {
        return this.coins;
    }

    public void setCoins(String coins) {
        this.coins = coins;
    }
}
