package com.rag.ragdemo.embedding;

import com.rag.ragdemo.chunking.ChunkingOrchestrator;
import com.rag.ragdemo.chunking.ChunkingOrchestratorTest;
import com.rag.ragdemo.chunking.model.Chunk;
import com.rag.ragdemo.ingestion.IngestionOrchestrator;
import com.rag.ragdemo.ingestion.model.IngestedDocument;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class EmbeddingIngestionTest {
    private static final Logger log = LoggerFactory.getLogger(ChunkingOrchestratorTest.class);

    @Autowired
    private IngestionOrchestrator ingestionOrchestrator;

    @Autowired
    private ChunkingOrchestrator chunkingOrchestrator;

    @Autowired
    private  ChunkEmbeddingService chunkEmbeddingService;

    @Test
    void testEmbedding() throws Exception {
        List<IngestedDocument> documents = ingestionOrchestrator.ingestAll();
        IngestedDocument document = documents.get(0);

        List<Chunk> chunks = chunkingOrchestrator.chunk(document);
        for(Chunk chunk: chunks)
    }
}
