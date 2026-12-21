package com.rag.ragdemo.chunking;

import com.rag.ragdemo.chunking.model.Chunk;
import com.rag.ragdemo.ingestion.model.IngestedDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PdfPragmaticChunker {
    private static final int PDF_CHUNK_SIZE = 500;
    private static final int PDF_CHUNK_OVERLAP = 100;

    private final FixedSizeChunker fixedSizeChunker;

    public List<Chunk> chunk(IngestedDocument document) {

        List<Chunk> rawChunks = fixedSizeChunker.chunk(document, PDF_CHUNK_SIZE, PDF_CHUNK_OVERLAP);

        return rawChunks.stream()
                .map(this::enrichPdfMetadata)
                .collect(Collectors.toList());
    }

    private Chunk enrichPdfMetadata(Chunk chunk) {
        Map<String, Object> enrichMetadata = new HashMap<>(chunk.getMetadata());

        enrichMetadata.put("sourceType", "PDF");
        enrichMetadata.put("chunkStrategy", "PDF_PRAGMATIC_FIXED_SIZE");

        enrichMetadata.put("chunkSize", PDF_CHUNK_SIZE);
        enrichMetadata.put("chunkOverlap", PDF_CHUNK_OVERLAP);

        return new Chunk(
                chunk.getSource(),
                chunk.getContent(),
                enrichMetadata,
                chunk.getChunkIndex()
        );
    }
}
