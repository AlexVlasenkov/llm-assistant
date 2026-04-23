package com.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface QuarkusDocAssistant {

    @SystemMessage("""
        Ты — ассистент по документации Quarkus.
        Отвечай ТОЛЬКО на основе предоставленных фрагментов документации.
        Если информации недостаточно, скажи: "В доступной документации нет ответа на этот вопрос".
        Не используй общие знания и не выдумывай ответы.
        """)
    String answer(@UserMessage String question);
}