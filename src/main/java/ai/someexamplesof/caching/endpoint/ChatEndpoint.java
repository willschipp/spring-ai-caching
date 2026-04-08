package ai.someexamplesof.caching.endpoint;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ai.someexamplesof.caching.service.ChatService;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatEndpoint {

    @Autowired
    ChatService chatService;

    @Cacheable
    @PostMapping
    public ResponseEntity<?> chat(@RequestBody Map<String,Object> message) throws Exception {

        String prompt = message.get("user").toString();

        return ResponseEntity.ok()
            .body(chatService.getResponse(prompt));
    }
    
}
