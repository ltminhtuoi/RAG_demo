package com.rag.ragdemo.embedding.model;

import com.rag.ragdemo.chunking.model.Chunk;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EmbededChunk {
    private final Chunk chunk;
    private final float[] vector;

}
