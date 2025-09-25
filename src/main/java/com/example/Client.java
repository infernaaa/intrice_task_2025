package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Client extends Thread {
    private static Socket clientSocket;
    private static BufferedReader in;
    private static BufferedWriter out;

    @Override
    public void run() {
        System.out.println("Клиент создан");
        try {
            clientSocket = new Socket("localhost", 8080);
            out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));
            while (true) {
                String word = "Тест";
                System.out.println("Клиент сказал сам себе: " + word+ "в потоке " + threadId());
                out.write(word + threadId() +"\n");
                out.flush();
                Thread.sleep(5000);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            System.out.println("Клиент умер");

        }
    }
}