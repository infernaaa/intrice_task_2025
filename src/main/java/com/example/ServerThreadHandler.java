package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

class ServerThreadHandler extends Thread {

    private ServerSocket server;
    private Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private ObjectMapper mapper;

    public ServerThreadHandler(Socket socket) throws IOException {
        this.mapper = new ObjectMapper();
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
                String line = in.readLine();
                System.out.println(mapper.writeValueAsString(line));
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


