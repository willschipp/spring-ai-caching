package ai.someexamplesof.caching.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mistralai.MistralAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {
    
    @Bean
    ChatClient mistrChatClient(MistralAiChatModel chatModel) {
        return ChatClient.create(chatModel);
    }

}
