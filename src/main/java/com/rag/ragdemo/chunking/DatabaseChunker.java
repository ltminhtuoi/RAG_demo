package com.rag.ragdemo.chunking;

import com.rag.ragdemo.chunking.model.Chunk;
import com.rag.ragdemo.ingestion.model.IngestedDocument;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatabaseChunker {
    public List<Chunk> chunk(IngestedDocument document) {
        return List.of(
                new Chunk(
                        document.getSource(),
                        document.getContent(),
                        document.getMetadata(),
                        0
                )
        );
    }
}
