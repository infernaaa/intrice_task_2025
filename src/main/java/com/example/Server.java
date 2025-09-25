package com.example;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedList;

public class Server extends Thread {
    private static final int PORT = 8080;
    private static LinkedList<ServerThreadHandler> serverList;
    private static SessionStorage story;
    private static Socket socket;
    private static ServerSocket serverSocket;

    public Server() {
        serverList = new LinkedList<>();
        start();
    }

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(PORT);
            try {
                while (true) {
                    socket = serverSocket.accept();
                    serverList.add(new ServerThreadHandler(socket));
                }
            } catch (IOException e) {
                System.err.println("Ошибка в подключении к серверу: " + e.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Ошибка в создании сервера: " + e.getMessage());
        }
    }
}


