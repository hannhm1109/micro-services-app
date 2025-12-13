package net.hananenhm.hananenhmbot.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RAGService {

    private final EmbeddingModel embeddingModel;
    private final List<DocumentWithEmbedding> documentStore = new ArrayList<>();

    @Autowired
    public RAGService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    /**
     * Charger un document (PDF ou TXT) dans le store
     */
    public void loadDocument(String filePath) {
        try {
            List<Document> documents = new ArrayList<>();
            File file = new File(filePath);

            System.out.println("Chargement du fichier: " + filePath);
            System.out.println("Extension: " + file.getName());

            if (file.getName().toLowerCase().endsWith(".pdf")) {
                System.out.println("Traitement comme PDF");
                // Lire le PDF
                PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(
                        new FileSystemResource(file)
                );
                documents = pdfReader.get();
            } else {
                System.out.println("Traitement comme fichier texte");
                // Lire un fichier texte simple
                String content = new String(Files.readAllBytes(Paths.get(filePath)));
                documents.add(new Document(content));
            }

            // Découper en chunks
            TextSplitter textSplitter = new TokenTextSplitter();
            List<Document> chunks = textSplitter.apply(documents);

            System.out.println("Nombre de chunks: " + chunks.size());

            // Créer les embeddings et stocker
            for (Document chunk : chunks) {
                String content = chunk.getText();
                EmbeddingResponse response = embeddingModel.embedForResponse(
                        Collections.singletonList(content)
                );
                float[] embedding = response.getResults().get(0).getOutput();
                documentStore.add(new DocumentWithEmbedding(content, embedding));
            }

            System.out.println("✅ Document chargé avec succès : " + chunks.size() + " chunks");
        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors du chargement du document: " + e.getMessage(), e);
        }
    }

    /**
     * Rechercher des documents similaires à une question
     */
    public List<String> search(String query, int topK) {
        if (documentStore.isEmpty()) {
            return Collections.emptyList();
        }

        // Créer l'embedding de la question
        EmbeddingResponse queryResponse = embeddingModel.embedForResponse(
                Collections.singletonList(query)
        );
        float[] queryEmbedding = queryResponse.getResults().get(0).getOutput();

        // Calculer la similarité cosinus avec tous les documents
        return documentStore.stream()
                .map(doc -> new ScoredDocument(doc, cosineSimilarity(queryEmbedding, doc.embedding)))
                .sorted((a, b) -> Double.compare(b.score, a.score))
                .limit(topK)
                .map(sd -> sd.document.content)
                .collect(Collectors.toList());
    }

    /**
     * Obtenir le contexte pour une question
     */
    public String getContext(String query) {
        List<String> similarDocs = search(query, 3);

        if (similarDocs.isEmpty()) {
            return "Aucun contexte disponible.";
        }

        return String.join("\n\n", similarDocs);
    }

    /**
     * Calculer la similarité cosinus entre deux vecteurs
     */
    private double cosineSimilarity(float[] vec1, float[] vec2) {
        double dotProduct = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;

        for (int i = 0; i < vec1.length; i++) {
            dotProduct += vec1[i] * vec2[i];
            norm1 += vec1[i] * vec1[i];
            norm2 += vec2[i] * vec2[i];
        }

        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    // Classes internes
    private static class DocumentWithEmbedding {
        String content;
        float[] embedding;

        DocumentWithEmbedding(String content, float[] embedding) {
            this.content = content;
            this.embedding = embedding;
        }
    }

    private static class ScoredDocument {
        DocumentWithEmbedding document;
        double score;

        ScoredDocument(DocumentWithEmbedding document, double score) {
            this.document = document;
            this.score = score;
        }
    }
}