package springAI.springAI.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import springAI.springAI.entity.Tut;
import springAI.springAI.service.ChatService;

import java.util.List;

@RestController
@RequestMapping
public class ChatController {

//    private ChatClient chatClient;

//    public  ChatController(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder.build();
//    }

    private ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

//    private ChatClient openAiChatClient;
//    private ChatClient googleGenAiChatClient;

//    public ChatController(@Qualifier("openAiChatClient") ChatClient openAiChatModel, @Qualifier("googleAiChatClient") ChatClient googleGenAiChatModel){
//        this.openAiChatClient = openAiChatModel;
//        this.googleGenAiChatClient = googleGenAiChatModel;
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value = "q") String q
    ){
        return ResponseEntity.ok(chatService.chat(q));
    }

}
