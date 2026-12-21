package com.rag.ragdemo.prompt;

import com.rag.ragdemo.prompt.model.ChatPrompt;
import com.rag.ragdemo.prompt.model.PromptContext;
import com.rag.ragdemo.prompt.model.SystemInstructions;
import com.rag.ragdemo.retrieval.RetrievalService;
import com.rag.ragdemo.retrieval.model.RetrievalResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromptOrchestrator {

    private final RetrievalService retrievalService;
    private final ContextBuilder contextBuilder = new ContextBuilder();
    private final SystemPromptLoader systemPromptLoader = new SystemPromptLoader();
    private final GroundingPolicy groundingPolicy = new GroundingPolicy();

    public ChatPrompt build(String question) {

        RetrievalResult retrievalResult = retrievalService.retrieve(question);

        PromptContext promptContext = contextBuilder.build(retrievalResult);

        String rule = groundingPolicy.groundingRules(promptContext);

        SystemInstructions systemInstructions = systemPromptLoader.load();

        return new ChatPrompt(systemInstructions, promptContext,  rule);
    }
}
