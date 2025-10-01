package dk.immersenit.telegram.control;

import dk.immersenit.telegram.entity.SendTelegramUpdate;
import io.quarkus.logging.Log;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class LearnerOrchestrator {

    @Inject
    @RestClient
    TelegramClient client;

    @Inject
    OllamaAgent agentService;

    @ConfigProperty(name = "apikey")
    String apiKey;

    @Scheduled(every = "50m")
    public void sendGroupMessage() {
        String chatId = "8182736517";
        String response = agentService.topicInformation("Computer Progamming", """
               Provide me information on topics related to computer programming.
               Give me a response where you give me a question, and provide me with the answer below. 
                """);
        Log.info("Forwarding group message to chat: " + chatId);

        SendTelegramUpdate update = new SendTelegramUpdate(chatId, response);
        client.sendMessage(apiKey, update);
    }
}
