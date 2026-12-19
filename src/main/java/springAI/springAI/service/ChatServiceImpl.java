package springAI.springAI.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import springAI.springAI.entity.Tut;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @Override
    public Tut chat(String query){
//        String prompt = "Hi groq how are you?";

        Prompt promt1 = new Prompt(query);

        Tut tutorials = chatClient
                .prompt(promt1)
                .call()
                .entity(Tut.class);

        return tutorials;
    }
}
