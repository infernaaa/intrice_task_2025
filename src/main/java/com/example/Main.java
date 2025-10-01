package com.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Server server = new Server();
        Thread.sleep(5000);
       Client client = new Client();
       client.start();
    }
}
