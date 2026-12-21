package com.rag.ragdemo.embedding;

import com.rag.ragdemo.chunking.model.Chunk;
import com.rag.ragdemo.embedding.model.EmbededChunk;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class  ChunkEmbeddingService {
    private final EmbeddingModel embeddingModel;

    public EmbededChunk embed(Chunk chunk) {
        float[] vector = embeddingModel.embed(chunk.getContent());
        return new EmbededChunk(chunk, vector);
    }
}
