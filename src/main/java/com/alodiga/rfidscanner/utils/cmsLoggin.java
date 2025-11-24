package com.alodiga.rfidscanner.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class cmsLoggin {

    private static String idToken;

    public static String authenticate() throws Exception {
        URL url = new URL("http://localhost:4053/api/authenticate");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        String jsonInputString = "{\"username\":\"admin\",\"password\":\"admin\",\"rememberMe\":true}";

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int code = con.getResponseCode();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder response = new StringBuilder();
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(response.toString());
            idToken = rootNode.get("id_token").asText();
            return idToken;
        }
    }

    public static String getIdToken() {
        return idToken;
    }

    public static void main(String[] args) {
        try {
            String token = authenticate();
            System.out.println("Token recibido: " + token);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
