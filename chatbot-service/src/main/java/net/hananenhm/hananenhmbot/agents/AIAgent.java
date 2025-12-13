package net.hananenhm.hananenhmbot.agents;

import net.hananenhm.hananenhmbot.rag.RAGService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author hanane
 **/
@Component
public class AIAgent {
    private ChatClient chatClient;

    @Autowired
    private RAGService ragService;

    public AIAgent(ChatClient.Builder builder, ChatMemory memory, ToolCallbackProvider tools) {
        Arrays.stream(tools.getToolCallbacks()).forEach(tool -> {
            System.out.println("-------------------");
            System.out.println(tool.getToolDefinition());
            System.out.println("-------------------");
        });
        this.chatClient = builder
                .defaultSystem("""
                        You are a helpful AI assistant. Answer the user's questions in a friendly and informative way.
                        If you receive context from documents, use it to answer the question accurately.
                        If you don't know the answer, be honest about it.
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                .defaultToolCallbacks(tools)
                .build();
    }

    public String sendMessage(String message) {
        // Récupérer le contexte RAG
        String context = ragService.getContext(message);

        // Si on a du contexte, l'ajouter au message
        String enhancedMessage = message;
        if (!context.equals("Aucun contexte disponible.")) {
            enhancedMessage = "Context from documents:\n" + context + "\n\nUser question: " + message;
        }

        return chatClient.prompt()
                .user(enhancedMessage)
                .call().content();
    }
}