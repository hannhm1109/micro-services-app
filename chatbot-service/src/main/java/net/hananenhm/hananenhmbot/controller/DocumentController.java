package net.hananenhm.hananenhmbot.controller;

import net.hananenhm.hananenhmbot.rag.RAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    @Autowired
    private RAGService ragService;

    private static final String UPLOAD_DIR = "uploads/";

    @PostMapping("/upload")
    public ResponseEntity<String> uploadDocument(@RequestParam("file") MultipartFile file) {
        try {
            // Créer le dossier uploads s'il n'existe pas
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Sauvegarder le fichier
            String fileName = file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.write(filePath, file.getBytes());

            // Charger le document dans le RAG
            ragService.loadDocument(filePath.toString());

            return ResponseEntity.ok("Document chargé avec succès : " + fileName);
        } catch (IOException e) {
            return ResponseEntity.badRequest()
                    .body("Erreur lors de l'upload : " + e.getMessage());
        }
    }

    @GetMapping("/search")
    public ResponseEntity<String> searchDocuments(@RequestParam String query) {
        String context = ragService.getContext(query);
        return ResponseEntity.ok(context);
    }
}