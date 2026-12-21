package com.rag.ragdemo.ingestion;

import com.rag.ragdemo.ingestion.db.DatabaseIngestionService;
import com.rag.ragdemo.ingestion.model.IngestedDocument;
import com.rag.ragdemo.ingestion.pdf.PdfIngestionService;
import com.rag.ragdemo.ingestion.wiki.WikiIngestionService;
import com.rag.ragdemo.lifecycle.model.KnowledgeRequest;
import com.rag.ragdemo.lifecycle.model.SourceType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IngestionOrchestrator {

    private final PdfIngestionService pdfIngestionService;
    private final WikiIngestionService wikiIngestionService;
    private final DatabaseIngestionService databaseIngestionService;

    public List<IngestedDocument> ingest(KnowledgeRequest request) throws Exception{
        SourceType source = request.getSourceType();
        if (source.equals(SourceType.PDF)) {
            return pdfIngestionService.ingest(request.getName());
        }
        if (source.equals(SourceType.WIKI)) {
            return wikiIngestionService.ingest(request.getName());
        }
        if (source.equals(SourceType.DATABASE)) {
            return databaseIngestionService.ingest(request.getName());
        }
        return Collections.emptyList();
    }

    public List<IngestedDocument> ingestAll() throws  Exception {
        List<IngestedDocument> docs = new ArrayList<>();
        docs.addAll(pdfIngestionService.ingestPdfs());
        docs.addAll(wikiIngestionService.ingestWikiFiles());
        docs.addAll(databaseIngestionService.ingestDatabaseContent());
        return docs;
    }

}
