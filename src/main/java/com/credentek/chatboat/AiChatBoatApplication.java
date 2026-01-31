package com.credentek.chatboat;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiChatBoatApplication {

	private static final Logger log = LogManager.getLogger(AiChatBoatApplication.class);

	public static void main(String[] args) {

		SpringApplication.run(AiChatBoatApplication.class, args);

		String releaseDate = "16 July 2024";
		String releaseVersion = "1.0.0";

		log.info("*********************************************");
		log.info("Chat Boat Translator Service Start Successfully.");
		log.info("releaseDate :" + releaseDate);
		log.info("releaseVersion :" + releaseVersion);
		log.info("*********************************************");
	}

}
