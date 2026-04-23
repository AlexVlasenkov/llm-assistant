package com.llm.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ChatResponse(
    @JsonProperty("answer") String answer,
    @JsonProperty("fromKnowledgeBase") boolean fromKnowledgeBase
) {}