package ai.someexamplesof.caching.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    
    @Autowired
    ChatClient chatClient;

    @Value("${prompt.system}")
    String systemPrompt;

    public String getResponse(String prompt) throws Exception {
        return chatClient.prompt(systemPrompt)
                .user(prompt)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
    }

}
