package com.example;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

class ServerThreadHandler extends Thread {

    private Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private static ServerSocket server;

    public ServerThreadHandler(Socket socket) throws IOException {
        this.socket = socket;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        start();
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Server started");
            while (true) {
                System.out.println(in.readLine());
            }

        } catch (Exception e) {
            System.err.println("Сервер не запустился" + e.getMessage());
        } finally {
            System.err.println("Попытка закрытия сокета сервера");
            try {
                server.close();
            } catch (IOException e) {
                System.err.println("Сокет сервера закрылся неудачно" + e.getMessage());
            }
            System.err.println("Сервер закрылся");
        }
    }
}


