package com.example.session.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.ai.session.tool.SessionRecallTools;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class SessionChatConfiguration {

	@Bean
	ChatClient sessionChatClient(ChatClient.Builder builder, SessionService sessionService,
			SessionRecallTools sessionRecallTools) {
		return builder.defaultAdvisors(SessionAdvisors.builder(sessionService)
				.compaction(new TurnCountTrigger(40), WindowCompactionStrategy.builder().lastTurns(20).build())
				.sessionIdInToolContext(true)
				.build())
				.defaultTools(sessionRecallTools)
				.build();
	}

	@Bean
	SessionRecallTools sessionRecallTools(SessionService sessionService) {
		return SessionRecallTools
				.builder(sessionService)
				.build();
	}
}
