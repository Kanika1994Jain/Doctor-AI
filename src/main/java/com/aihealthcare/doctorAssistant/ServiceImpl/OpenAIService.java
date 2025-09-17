package com.aihealthcare.doctorAssistant.ServiceImpl;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final String endpoint = "https://api.openai.com/v1/chat/completions";

    public String getLLMResponse(List<Map<String, String>> messages) throws IOException {
        OkHttpClient client = new OkHttpClient();

        ObjectMapper mapper = new ObjectMapper();

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-4");
        requestBody.put("messages", messages);
        requestBody.put("temperature", 0.7);

        okhttp3.RequestBody body = okhttp3.RequestBody.create(
        	    MediaType.parse("application/json"),
        	    mapper.writeValueAsString(requestBody)
        	);

        Request request = new Request.Builder()
                .url(endpoint)
                .header("Authorization", "Bearer " + apiKey)
                .post((okhttp3.RequestBody) body)
                .build();

        okhttp3.Response response = client.newCall(request).execute();

        if (!response.isSuccessful()) {
            throw new IOException("OpenAI API Error: " + response);
        }

        JsonNode jsonNode = mapper.readTree(response.body().string());
        return jsonNode.get("choices").get(0).get("message").get("content").asText();
    }
}
