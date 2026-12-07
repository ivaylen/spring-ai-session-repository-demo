package com.example.session.web;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionController {

	private final ChatClient chatClient;
	private final ChatClient sessionChatClient;

	public SessionController(ChatClient.Builder chatClientBuilder, ChatClient sessionChatClient) {
		this.chatClient = chatClientBuilder.build();
		this.sessionChatClient = sessionChatClient;
	}

	@GetMapping("/ask")
	String ask(@RequestParam String question, @RequestParam(required = false) String sessionId) {
		if (StringUtils.hasText(sessionId)) {
			return askInSession(question, sessionId);
		}
		return chatClient.prompt(question).call().content();
	}

	@GetMapping("/{user}/ask")
	String askForUser(@PathVariable String user, @RequestParam String question) {
		return askInSession(question, user);
	}

	private String askInSession(String question, String sessionId) {
		return sessionChatClient.prompt(question)
				.advisors(SessionAdvisors.session(sessionId))
				.call()
				.content();
	}
}
