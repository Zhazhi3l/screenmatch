package com.AluraCursos.screenmatch.service;

import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;

public class ConsultaChatGPT {
    private final static String API_KEY = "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";
    public static String obtenerTraduccion(String texto) {
        OpenAiService service = new OpenAiService(API_KEY);

        CompletionRequest requisicion = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")
                .prompt("traduce a español el siguiente texto: " + texto)
                .maxTokens(1000)
                .temperature(0.7)
                .build();

        var respuesta = service.createCompletion(requisicion);
        return respuesta.getChoices().get(0).getText();
    }
}
