package com.example.quiz;

import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

public class GeminiHelper {

    private static final String API_KEY =
            "AQ.Ab8RN6IZW5scPozedVm0zr1ixochAzBMWwR09rndH7cRE_e_1w";

    public interface GeminiCallback {
        void onResponse(String text);
    }

    public static void generateFeedback(
            String prompt,
            GeminiCallback callback)
    {
        OkHttpClient client =
                new OkHttpClient();

        MediaType JSON =
                MediaType.parse("application/json");

        try {

            JSONObject body =
                    new JSONObject();

            JSONArray contents =
                    new JSONArray();

            JSONObject content =
                    new JSONObject();

            JSONArray parts =
                    new JSONArray();

            JSONObject part =
                    new JSONObject();

            part.put("text", prompt);

            parts.put(part);

            content.put("parts", parts);

            contents.put(content);

            body.put("contents", contents);

            Request request =
                    new Request.Builder()
                            .url(
                                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key="
                                            + API_KEY)
                            .post(
                                    RequestBody.create(
                                            body.toString(),
                                            JSON))
                            .build();

            client.newCall(request)
                    .enqueue(new Callback() {

                        @Override
                        public void onFailure(
                                Call call,
                                IOException e)
                        {
                            callback.onResponse(
                                    "NETWORK ERROR:\n" + e.getMessage());
                        }

                        @Override
                        public void onResponse(
                                Call call,
                                Response response)
                                throws IOException {

                            try {

                                String result =
                                        response.body()
                                                .string();

                                JSONObject obj =
                                        new JSONObject(
                                                result);

                                String text =
                                        obj.getJSONArray(
                                                        "candidates")
                                                .getJSONObject(0)
                                                .getJSONObject(
                                                        "content")
                                                .getJSONArray(
                                                        "parts")
                                                .getJSONObject(0)
                                                .getString(
                                                        "text");

                                callback.onResponse(
                                        text);

                            } catch (Exception e) {

                                callback.onResponse(
                                        "AI ERROR:\n" + e.getMessage());
                            }
                        }
                    });

        } catch (Exception e) {

            callback.onResponse(
                    "AI ERROR:\n" + e.getMessage());
        }
    }
}