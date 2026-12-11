package springAI.springAI.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    @Autowired
    public OpenAiChatModel chatModel;

//    public ChatController(OpenAiChatModel chatModel) {
//        this.chatModel = chatModel;
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value = "q") String q
    ){
        String resultResponse = chatModel.call(q);
        return ResponseEntity.ok(resultResponse);
    }

}
