package com.rag.ragdemo.chunking;

import com.rag.ragdemo.chunking.model.Chunk;
import com.rag.ragdemo.ingestion.IngestionOrchestrator;
import com.rag.ragdemo.ingestion.model.IngestedDocument;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class PdfPragmaticChunkerTest {
    private static final Logger log = LoggerFactory.getLogger(WikiSemanticChunkerTest.class);

    @Autowired
    private IngestionOrchestrator ingestionOrchestrator;

    @Autowired
    private PdfPragmaticChunker pdfChunker;

    @Test
    void chunk_pdf_with_pragmatic_strategy() throws Exception {
        List<IngestedDocument> documents = ingestionOrchestrator.ingestAll();

        IngestedDocument pdfDoc = documents.stream()
                .filter(d -> d.getSource().equals("PDF"))
                .findFirst()
                .orElseThrow();

        List<Chunk> chunks = pdfChunker.chunk(pdfDoc);
        log.info("PDF Source: {}", pdfDoc.getSource());
        log.info("Total chunks: {}", chunks.size());

        for (Chunk chunk : chunks) {
            log.info("---- Chunk {} ----", chunk.getChunkIndex());
            log.info("Metadata: {}", chunk.getMetadata());
            log.info(chunk.getContent());
        }
    }
}
