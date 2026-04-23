package com.llm;

import com.llm.dto.ChatRequest;
import com.llm.dto.ChatResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

@Path("/api/chat")
@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ChatResource {

    @Inject
    QuarkusDocAssistant assistant;

    @POST
    @Operation(summary = "Получить ответ на вопрос по документации Quarkus")
    @APIResponse(responseCode = "200", description = "Ответ от ассистента")
    public ChatResponse chat(ChatRequest request) {
        if (request.question() == null || request.question().isBlank()) {
            return new ChatResponse("Пожалуйста, задайте вопрос.", false);
        }

        String answer = assistant.answer(request.question().trim());
        return new ChatResponse(answer, true);
    }

    @GET
    @Path("/health")
    @Operation(summary = "Проверка работоспособности")
    @APIResponse(responseCode = "200", description = "OK")
    public String health() {
        return "OK";
    }
}