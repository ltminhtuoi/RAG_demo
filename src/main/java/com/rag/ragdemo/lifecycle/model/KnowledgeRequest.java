package com.rag.ragdemo.lifecycle.model;

import com.rag.ragdemo.lifecycle.model.SourceType;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class KnowledgeRequest {
    private final SourceType sourceType;
    private final String name;
}
