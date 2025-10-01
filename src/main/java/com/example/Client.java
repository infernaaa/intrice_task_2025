package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.Socket;
import java.util.Random;

public class Client extends Thread {
    private Socket clientSocket;
    private BufferedReader in;
    private BufferedWriter out;
    private ClientInfo clientInfo;
    private ObjectMapper mapper;

    public Client() {
        this.mapper = new ObjectMapper();
        clientInfo = new ClientInfo();
        start();
    }

    @Override
    public void run() {
        System.out.println("Клиент создан");
        try {
            clientSocket = new Socket("localhost", 8080);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));
            while (true) {
                sendEnvelope(makeEnvelopeForBet(22));
                System.out.println(clientInfo.getUuid());
                Thread.sleep(5000);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            System.out.println("Клиент умер");

        }
    }

    private Envelope makeRandomBet() {
        return new Envelope(clientInfo.getUuid().toString(),
                String.valueOf(new Random().nextDouble(clientInfo.getCoins())) + 1);
    }

    private Envelope makeEnvelopeForBet(double coins) {
        return new Envelope(clientInfo.getUuid().toString(), String.valueOf(coins));
    }

    private Envelope makeEnvelopeForCheckBalance() {
        return new Envelope(clientInfo.getUuid().toString(), Actions.CHECK_BALANCE);
    }

    private void sendEnvelope(Envelope envelope) throws IOException {

        out.write(mapper.writeValueAsString(envelope)+ "\n");
        out.flush();
    }
}