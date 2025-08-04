package com.Entities;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class MessageController {
	private final MessageRepository messageRepository;

	  public MessageController(MessageRepository messageRepository) {
	    this.messageRepository = messageRepository;
	  }
	  @GetMapping("/messages")
	  public Iterable<Message> findAllMessages() {
	    return this.messageRepository.findAll();
	  }

}
