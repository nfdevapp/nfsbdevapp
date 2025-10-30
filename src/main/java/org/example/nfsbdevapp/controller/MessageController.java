package org.example.nfsbdevapp.controller;

import org.example.nfsbdevapp.model.Message;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final List<Message> messages = new ArrayList<>();

    //http://localhost:8080/api/messages
    @GetMapping
    public List<Message> getAlllMessages() {
        return messages;
    }

    //http://localhost:8080/api/messages => in Body params übergeben
    @PostMapping
    public void addMessage(@RequestBody Message message) {
        messages.add(message);
    }

    //http://localhost:8080/api/messages/1
    @DeleteMapping("/{id}")
    public void deleteMssage(@PathVariable String  id) {
        messages.removeIf(message -> message.id().equals(id));
    }
}
