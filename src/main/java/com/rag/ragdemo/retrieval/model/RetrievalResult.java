package com.rag.ragdemo.retrieval.model;

import com.rag.ragdemo.chunking.model.Chunk;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RetrievalResult {

    private List<Chunk> chunks;

}