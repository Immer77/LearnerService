package dk.immersenit.telegram.control;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@RegisterAiService(modelName = "learningModel")
@SystemMessage("""
        Act as a model with expertise within computer programming, talk about the following: java, go programming, network, cyber security, SAP CAP
        """)
public interface OllamaAgent {

    @UserMessage("Topic: {topic} prompt: {input}")
    String topicInformation(String topic, String input);

}
