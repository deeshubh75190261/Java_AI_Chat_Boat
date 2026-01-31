package com.credentek.chatboat.controller;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.chatboat.service.SplitSentenceService;

import net.sf.json.JSONObject;

@RestController
public class HomeController {

	public static final Logger log = LogManager.getLogger(HomeController.class);

	@Autowired
	SplitSentenceService splitSentenceService;

	@GetMapping("/chatBoatTranslatorHome")
	public ResponseEntity<String> homePage() {

		log.info("Welcome Home :..............");

		return ResponseEntity.status(HttpStatus.OK).body("Success");
	}

	@PostMapping("/getSentence")
	public ResponseEntity<JSONObject> splitSentenceGetway(@RequestBody Map<String, String> requestSentence) {

		log.info("Inside splitSentense :" + requestSentence);

		JSONObject jsonData = new JSONObject();
		try {
			String[] splitSentence = requestSentence.get("requestSentense").split(" ");

			jsonData = splitSentenceService.searchLanguageOnSentence(splitSentence);

		} catch (Exception e) {
			log.error("Error in splitSentence : ", e);
		}

		return new ResponseEntity<>(jsonData, HttpStatus.OK);
	}

	@PostMapping("/duplicateStringRemove")
	public ResponseEntity<String> duplicateStringRemove(@RequestBody Map<String, String> inputLanguage) {

		log.info("Inside duplicateStringRemove :" + inputLanguage);

		String remarks = "";
		String language = inputLanguage.get("language");
		try {

			if (!language.isEmpty()) {
				remarks = splitSentenceService.removeDuplicatesFromFile(language);
			} else {
				remarks = "Please give valid language";
			}
		} catch (Exception e) {
			log.error("Error in duplicateStringRemove : ", e);
		}

		return new ResponseEntity<>(remarks, HttpStatus.OK);
	}

	@PostMapping("/duplicateKeyRemoveFromFile")
	public ResponseEntity<String> removeDuplicatesFromMapFile(@RequestBody Map<String, String> inputLanguage) {

		log.info("Inside removeDuplicatesFromMapFile :" + inputLanguage);

		String remarks = "Success";
		String language = inputLanguage.get("language");
		try {
			if (!language.isEmpty()) {
				remarks = splitSentenceService.removeDuplicatesFromMapFile(language);
			} else {
				remarks = "Please give valid language";
			}

		} catch (Exception e) {
			log.error("Error in removeDuplicatesFromMapFile : ", e);
		}

		return new ResponseEntity<String>(remarks, HttpStatus.OK);
	}
}
