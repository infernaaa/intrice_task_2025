package com.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Server server = new Server();
        Thread.sleep(5000);
        for (int i = 0; i < 6; i++) {
            Client client = new Client();
            Thread.sleep(20);
            client.start();
        }

    }
}
