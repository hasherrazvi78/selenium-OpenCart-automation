package com.mycompany.opencart.utils;

import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GenAIHelper {
    private static final OkHttpClient client = new OkHttpClient();
    public static Map<String, String> generateUserData() {
        String provider = ConfigReader.get("genai.provider");
        String apiKey = ConfigReader.get("genai.api.key");
        if (apiKey == null || apiKey.isBlank() || apiKey.equals("PUT_YOUR_API_KEY_HERE")) {
            throw new RuntimeException("GenAI API key is not configured.");
        }
        String prompt = "Generate a realistic test user for an e-commerce site. Provide an email and a secure password in a simple JSON format like: {\"email\":\"...\",\"password\":\"...\"}";
        try {
            String responseText = "openai".equalsIgnoreCase(provider) ? callOpenAI(apiKey, prompt) : callGemini(apiKey, prompt);
            return parseJsonResponse(responseText);
        } catch (IOException e) {
            throw new RuntimeException("GenAI API call failed: " + e.getMessage(), e);
        }
    }
    private static String callOpenAI(String apiKey, String prompt) throws IOException {
        String url = ConfigReader.get("genai.api.url");
        if (url == null || url.isBlank()) url = "https://api.openai.com/v1/chat/completions";
        JSONObject payload = new JSONObject()
                .put("model", "gpt-4o-mini")
                .put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", prompt)))
                .put("response_format", new JSONObject().put("type", "json_object"));
        RequestBody body = RequestBody.create(payload.toString(), MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder().url(url).header("Authorization", "Bearer " + apiKey).post(body).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected API response code: " + response);
            String responseBody = response.body().string();
            JSONObject jsonResponse = new JSONObject(responseBody);
            return jsonResponse.getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content");
        }
    }
    private static String callGemini(String apiKey, String prompt) throws IOException {
        String url = ConfigReader.get("genai.api.url");
        if (url == null || url.isBlank()) {
            url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent?key=" + apiKey;
        }
        JSONObject content = new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", prompt)));
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(content));
        RequestBody body = RequestBody.create(payload.toString(), MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder().url(url).post(body).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected API response code: " + response);
            String responseBody = response.body().string();
            JSONObject jsonResponse = new JSONObject(responseBody);
            String text = jsonResponse.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text");
            return text.replaceAll("```json", "").replaceAll("```", "").trim();
        }
    }
    private static Map<String, String> parseJsonResponse(String jsonString) {
        Map<String, String> userData = new HashMap<>();
        try {
            JSONObject json = new JSONObject(jsonString);
            userData.put("email", json.getString("email"));
            userData.put("password", json.getString("password"));
        } catch (Exception e) {
            userData.put("email", "fallback-user-" + System.currentTimeMillis() + "@example.com");
            userData.put("password", "FallbackPass123!");
        }
        return userData;
    }
}