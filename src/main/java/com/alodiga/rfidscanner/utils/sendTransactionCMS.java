package com.alodiga.rfidscanner.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class sendTransactionCMS {

    public static String sendTransaction(String token, String deviceID, String cardId) throws Exception {
        URL url = new URL("http://localhost:4053/api/transactions/card-use-in-rfid-device");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setRequestProperty("Authorization", "Bearer " + token);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        String jsonBody = String.format("{\"deviceID\":\"%s\", \"cardId\":\"%s\"}", deviceID, cardId);

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = jsonBody.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int responseCode = con.getResponseCode();
        try (
            BufferedReader br = new BufferedReader(
                new InputStreamReader(
                    responseCode >= 200 && responseCode < 300 ? con.getInputStream() : con.getErrorStream(),
                    StandardCharsets.UTF_8
                )
            )
        ) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }
            return response.toString();
        }
    }

    public static void main(String[] args) {
        try {
            // Ejemplo de uso:
            String token = "tu_id_token_aqui";
            String deviceID = "3fa85f64-5717-4562-b3fc-2c963f66afa6";
            String cardId = "3AFF2B3F";

            String response = sendTransaction(token, deviceID, cardId);
            System.out.println("Respuesta: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
