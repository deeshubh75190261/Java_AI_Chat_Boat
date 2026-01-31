package com.credentek.chatboat.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import net.sf.json.JSONObject;

@Service
//@EnableAsync
public class SplitSentenceService {

	public static final Logger log = LogManager.getLogger(SplitSentenceService.class);
	
	private static final String LANGUAGE_FILES_PATH = "./Language_Files";
    
	Map<String, Integer> englishWords = new HashMap<>();
	Map<String, Integer> marathiWords = new HashMap<>();
	Map<String, Integer> hindiWords = new HashMap<>();

	Map<String, String> marathiMapWords = new HashMap<>();

	List<String> englishWNFList = new ArrayList<>();
	List<String> marathiWNFList = new ArrayList<>();
	List<String> hindiWNFList = new ArrayList<>();

	SplitSentenceService() {

		englishWords = loadEnglishLanguageFileData();

		marathiWords = loadMarathiLanguageFileData();

		hindiWords = loadHindiLanguageFileData();

		marathiMapWords = loadMarathiMapLanguageFileData();
	}

//	public void loadAllLists() {
//
//		englishWords = loadEnglishLanguageFileData();
//
//		marathiWords = loadMarathiLanguageFileData();
//
//		hindiWords = loadHindiLanguageFileData();
//
//		marathiMapWords = loadMarathiMapLanguageFileData();
//	}

	public void clearAllWNFLists() {
		englishWNFList.clear();
		marathiWNFList.clear();
		hindiWNFList.clear();
	}

	public JSONObject searchLanguageOnSentence(String[] splitSentence) {

		log.info("Inside searchLanguageOnSentence() : ");
//		loadAllLists();
		clearAllWNFLists();
		JSONObject percentageJsonData = new JSONObject();
//		double englishPercentage = 0.0;
//		double marathiPercentage = 0.0;
//		double hindiPercentage = 0.0;

		int sentenceLength = splitSentence.length;
		try {
			log.info("Given sentence split into length : " + sentenceLength);

			int englishWordFound = searchInEnglish(splitSentence);
			log.info("In English Search word found : " + englishWordFound);
			double englishPercentage = getPercentage(sentenceLength, englishWordFound);
			log.info("In English Search sentence percentage found : " + englishPercentage + " %");
			percentageJsonData.put("English", englishPercentage + " %");
			log.info("*******************");

			int marathiWordFound = searchInMarathi(splitSentence);
			log.info("In Marathi Search word found : " + marathiWordFound);
			double marathiPercentage = getPercentage(sentenceLength, marathiWordFound);
			log.info("In Marathi Search sentence percentage found : " + marathiPercentage + " %");
			percentageJsonData.put("Marathi", marathiPercentage + " %");
			log.info("*******************");

			int hindiWordFound = searchInHindi(splitSentence);
			log.info("In Hindi Search word found : " + hindiWordFound);
			double hindiPercentage = getPercentage(sentenceLength, hindiWordFound);
			log.info("In Hindi Search sentence percentage found : " + hindiPercentage + " %");
			percentageJsonData.put("Hindi", hindiPercentage + " %");
			log.info("*******************");

			// Multithreading impliments
//			Runnable searchEnglish = () -> {
//				int englishWordFound = searchInEnglish(splitSentence);
//				log.info("In English Search word found : " + englishWordFound);
//				double englishPercentage = getPercentage(sentenceLength, englishWordFound);
//				log.info("In English Search sentence percentage found : " + englishPercentage + " %");
//				percentageJsonData.put("English", englishPercentage + " %");
//				log.info("*******************");
//			};
//
//			Runnable searchMarathi = () -> {
//				int marathiWordFound = searchInMarathi(splitSentence);
//				log.info("In Marathi Search word found : " + marathiWordFound);
//				double marathiPercentage = getPercentage(sentenceLength, marathiWordFound);
//				log.info("In Marathi Search sentence percentage found : " + marathiPercentage + " %");
//				percentageJsonData.put("Marathi", marathiPercentage + " %");
//				log.info("*******************");
//			};
//
//			Runnable searchHindi = () -> {
//				int hindiWordFound = searchInHindi(splitSentence);
//				log.info("In Hindi Search word found : " + hindiWordFound);
//				double hindiPercentage = getPercentage(sentenceLength, hindiWordFound);
//				log.info("In Hindi Search sentence percentage found : " + hindiPercentage + " %");
//				percentageJsonData.put("Hindi", hindiPercentage + " %");
//				log.info("*******************");
//			};
//
//			// Create and start threads
//			Thread threadEnglish = new Thread(searchEnglish);
//			Thread threadMarathi = new Thread(searchMarathi);
//			Thread threadHindi = new Thread(searchHindi);
//
//			threadEnglish.start();
//			threadMarathi.start();
//			threadHindi.start();
//
//			// Optional: Wait for threads to finish
//			try {
//				threadEnglish.join();
//				threadMarathi.join();
//				threadHindi.join();
//			} catch (InterruptedException e) {
//				log.error("Error In : Wait Thread ", e);
//			}

			String finalLanguage = foundHigherLanguage(percentageJsonData);
//			addWNFInFile(finalLanguage);
			String sentence = detectedLanguageText(finalLanguage, splitSentence);
			percentageJsonData.put("Sentence in Deteteced Language", sentence);

		} catch (Exception e) {
			log.error("Error In : searchLanguageOnSentence", e);
		}
		return percentageJsonData;
	}

	public double getPercentage(int totalLength, int foundLength) {

		log.info("Inside getPercentage() : ");
		double percentage = 0.0;
		try {
			int value = foundLength;
			int total = totalLength;

			percentage = calculatePercentage(value, total);

		} catch (Exception e) {
			log.error("Error In : getPercentage", e);
		}
		return percentage;
	}

	public static double calculatePercentage(int value, int total) {
		if (total == 0) {
			return 0.0;
		}

		double percentage = (double) value / total * 100;
		return percentage;
	}

	private String foundHigherLanguage(JSONObject languageWithPercentage) {

		log.info("Inside foundHigherLanguage() :");
		String highestLanguage = "";
		try {

			Iterator<String> keys = languageWithPercentage.keys();

			double highestScore = -1;

			while (keys.hasNext()) {
				String key = keys.next();
				String value = languageWithPercentage.optString(key);
				double score = parsePercentage((value == null || value.isEmpty()) ? "0.0" : value);

				if (score > highestScore) {
					highestScore = score;
					highestLanguage = key;
				}
			}

			log.info(highestLanguage + " has the highest score of " + highestScore + " %.");

		} catch (Exception e) {
			log.error("Error In : foundHigherLanguage :", e);
		}
		return highestLanguage;
	}

	public String detectedLanguageText(String languString, String[] splitSentence) {

		StringBuffer sb = new StringBuffer();
		try {

			if ("Marathi".equals(languString)) {

				for (String str : splitSentence) {

					if (marathiMapWords.containsKey(str)) {

						sb.append(marathiMapWords.get(str)).append(" ");

					} else {
						sb.append("-").append(" ");
					}
				}
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		return sb.toString();
	}

	private static double parsePercentage(String percentage) {
		return Double.parseDouble(percentage.replace("%", "").trim());
	}

	private void addWNFInFile(String finalLanguage) {

		log.info("Inside addWNFInFile() : " + finalLanguage);

		try {

			if ("English".equalsIgnoreCase(finalLanguage)) {

				for (String word : englishWNFList) {
					appendWordToEnglishFile(word);
				}

			} else if ("Marathi".equalsIgnoreCase(finalLanguage)) {

				for (String word : marathiWNFList) {
					appendWordToMarathiFile(word);
				}

			} else if ("Hindi".equalsIgnoreCase(finalLanguage)) {

				for (String word : hindiWNFList) {
					appendWordToHindiFile(word);
				}
			}

		} catch (Exception e) {
			log.error("Error In : addWNFInFile :", e);
		}
	}

//	@Async
	private int searchInMarathi(String[] splitSentence) {
		log.info("Inside searchInMarathi() :");

		int foundWords = 0;
		try {
			for (String word : splitSentence) {
				word = (word.toLowerCase().replace(",", "").trim());
				if (marathiWords.containsKey(word)) {
					// Word found
					foundWords++;
				} else {
					// Word not found
					if (word.matches("[a-zA-Z]+")) {
						marathiWNFList.add(word);
					}
				}
			}
//			Thread.sleep(1000);
		} catch (Exception e) {
			log.error("Error In : searchInMarathi :", e);
		}

		return foundWords;
	}

//	@Async
	private int searchInHindi(String[] splitSentence) {

		log.info("Inside searchInHindi() :");

		int foundWords = 0;
		try {
			for (String word : splitSentence) {
				// String lowercaseWord = word.toLowerCase();
				word = (word.toLowerCase().replace(",", "").trim());
				if (hindiWords.containsKey(word)) {
					// Word found
					foundWords++;
				} else {
					// Word not found
					if (word.matches("[a-zA-Z]+")) {
						hindiWNFList.add(word);
					}
				}
			}
//			Thread.sleep(1000);
		} catch (Exception e) {
			log.error("Error In : searchInHindi :", e);
		}
		return foundWords;
	}

//	@Async
	private int searchInEnglish(String[] splitSentence) {

		log.info("Inside searchInEnglish() :");

		int foundWords = 0;
		try {
			for (String word : splitSentence) {
				word = (word.toLowerCase().replace(",", "").trim());
				if (englishWords.containsKey(word)) {
					// Word found
					foundWords++;
				} else {
					// Word not found
					if (word.matches("[a-zA-Z]+")) {
						englishWNFList.add(word);
					}
				}
			}
//			Thread.sleep(1000);
		} catch (Exception e) {
			log.error("Error In : searchInEnglish :", e);
		}
		return foundWords;
	}

	private Map<String, Integer> loadMarathiLanguageFileData() {
		log.info("Inside loadMarathiLanguageFileData() :");
		Map<String, Integer> marathiWords = new HashMap<>();

		try {
			String filePath = LANGUAGE_FILES_PATH + "/Marathi.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Marathi.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				for (String value : values) {
					String word = value.trim();
					if (!marathiWords.containsKey(word)) {
						int hashCode = value.hashCode();
						marathiWords.put(word, hashCode);
					} else {
						log.warn("Duplicate word found in Marathi.Txt : " + word);
					}
				}
			}
		} catch (Exception e) {
			log.error("Error In : loadMarathiLanguageFileData :", e);
		}

		return marathiWords;
	}

	private Map<String, Integer> loadHindiLanguageFileData() {
		log.info("Inside loadHindiLanguageFileData() :");
		Map<String, Integer> hindiWords = new HashMap<>();

		try {
			String filePath = LANGUAGE_FILES_PATH + "/Hindi.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Hindi.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				for (String value : values) {
					String word = value.trim();
					if (!hindiWords.containsKey(word)) {
						int hashCode = value.hashCode();
						hindiWords.put(word, hashCode);
					} else {
						log.warn("Duplicate word found in Hindi.Txt : " + word);
					}
				}
			}
		} catch (Exception e) {
			log.error("Error In : loadHindiLanguageFileData :", e);
		}

		return hindiWords;
	}

	private Map<String, String> loadMarathiMapLanguageFileData() {
		log.info("Inside loadMarathiMapLanguageFileData() :");
		Map<String, String> marathiMapWords = new HashMap<>();

		try {
			String filePath = LANGUAGE_FILES_PATH + "/MarathiMap.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/MarathiMap.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				for (String value : values) {
					if (!value.isEmpty()) {
						String word = value.trim();
						String[] entry = word.split("=");
						if (!marathiMapWords.containsKey(entry[0])) {
							marathiMapWords.put(entry[0], entry[1]);
						} else {
							log.warn("Duplicate word found in MarathiMap.Txt : " + word);
						}
					}
				}
			}
		} catch (Exception e) {
			log.error("Error In : loadMarathiMapLanguageFileData :", e);
		}

		return marathiMapWords;
	}

	private Map<String, Integer> loadEnglishLanguageFileData() {
		log.info("Inside loadEnglishLanguageFileData() :");
		Map<String, Integer> englishWords = new HashMap<>();

		try {
			
			String filePath = LANGUAGE_FILES_PATH + "/English.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/English.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				for (String value : values) {
					String word = value.trim();
					if (!englishWords.containsKey(word)) {
						int hashCode = value.hashCode();
						englishWords.put(word, hashCode);
					} else {
						log.warn("Duplicate word found in English.Txt : " + word);
					}
				}
			}
		} catch (Exception e) {
			log.error("Error In : loadEnglishLanguageFileData :", e);
		}

		return englishWords;
	}

	private void appendWordToEnglishFile(String word) {

		log.info("Inside appendWordToEnglishFile() :");

		try {
			String filePath = LANGUAGE_FILES_PATH + "/English.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/English.txt";
			FileWriter fw = new FileWriter(filePath, true);
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write("," + word);
			// bw.newLine();
			bw.close();
			fw.close();
			log.info("Word appended in to file English.txt : " + word);
		} catch (IOException e) {
			log.error("Error while appending word to file in appendWordToEnglishFile :", e);
		}
	}

	private void appendWordToHindiFile(String word) {

		log.info("Inside appendWordToHindiFile() :");

		try {
			String filePath = LANGUAGE_FILES_PATH + "/Hindi.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Hindi.txt";
			FileWriter fw = new FileWriter(filePath, true);
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write("," + word);
			// bw.newLine();
			bw.close();
			fw.close();
			log.info("Word appended in to file Hindi.txt : " + word);
		} catch (IOException e) {
			log.error("Error while appending word to file in appendWordToHindiFile :", e);
		}
	}

	private void appendWordToMarathiFile(String word) {

		log.info("Inside appendWordToMarathiFile() :");

		try {
			String filePath = LANGUAGE_FILES_PATH + "/Marathi.txt";
//			String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Marathi.txt";
			FileWriter fw = new FileWriter(filePath, true);
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write("," + word);
			// bw.newLine();
			bw.close();
			fw.close();
			log.info("Word appended in to file Marathi.txt : " + word);
		} catch (IOException e) {
			log.error("Error while appending word to file in appendWordToMarathiFile :", e);
		}
	}

	public String removeDuplicatesFromFile(String language) {

		log.info("Inside removeDuplicatesFromFile() :");

		Set<String> uniqueWords = new HashSet<>();
		String filePath = "";
		String remarks = "Success";
		Boolean flow = false;

		if ("Marathi".equals(language)) {
			filePath = LANGUAGE_FILES_PATH + "/Marathi.txt";
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Marathi.txt";
			flow = true;
		} else if ("Hindi".equals(language)) {
			filePath = LANGUAGE_FILES_PATH + "/Hindi.txt";
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Hindi.txt";
			flow = true;
		} else if ("English".equals(language)) {
			filePath = LANGUAGE_FILES_PATH + "/English.txt";
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/English.txt";
			flow = true;
		} else {
			flow = false;
			remarks = "Input language is not valid.";
		}

		if (flow) {

			try {
				FileInputStream fis = new FileInputStream(filePath);
				InputStreamReader isr = new InputStreamReader(fis);
				BufferedReader br = new BufferedReader(isr);

				String line;
				while ((line = br.readLine()) != null) {
					String[] words = line.split(",");
					for (String word : words) {
						word = (word.toLowerCase().trim());
						word = word.replaceAll("[^a-zA-Z0-9]", "");
						if (!word.isEmpty() && !word.matches("\\d+")) {
							uniqueWords.add(word);
						}
					}
				}
			} catch (IOException e) {
				log.info("Error In : removeDuplicatesFromFile in BufferedReader : ", e);
			}

			try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
				for (String word : uniqueWords) {
					bw.write(word);
					bw.write(",");
				}
			} catch (IOException e) {
				log.info("Error In : removeDuplicatesFromFile in BufferedWriter  : ", e);
			}
		}
		return remarks;
	}

	public String removeDuplicatesFromMapFile(String language) {

		log.info("Inside removeDuplicatesFromMapFile() :");

		String filePath = "";
		String remarks = "Success";
		Boolean flow = false;

		if ("Marathi".equals(language)) {
			filePath = LANGUAGE_FILES_PATH + "/MarathiMap.txt";
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/MarathiMap.txt";
			flow = true;
		}
//		else if ("Hindi".equals(language)) {
//
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/Hindi.txt";
//			flow = true;
//		} else if ("English".equals(language)) {
//
//			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/English.txt";
//			flow = true;
//		} 
		else {
			flow = false;
			remarks = "Input language is not valid.";
		}

		if (flow) {

			try {
				FileInputStream fis = new FileInputStream(filePath);
				InputStreamReader isr = new InputStreamReader(fis);
				BufferedReader br = new BufferedReader(isr);

				String line;
				while ((line = br.readLine()) != null) {
					String[] words = line.split(",");
					for (String word : words) {
						if (!word.isEmpty() && !word.matches("\\d+")) {
							String[] entry = word.split("=");

							marathiMapWords.put(entry[0], entry[1]);

						}
					}
				}
			} catch (IOException e) {
				log.info("Error In : removeDuplicatesFromMapFile in BufferedReader : ", e);
			}

			try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
				for (Map.Entry<String, String> entry : marathiMapWords.entrySet()) {
					bw.write(entry.toString());
					bw.write(",");
				}
			} catch (IOException e) {
				log.info("Error In : removeDuplicatesFromMapFile in BufferedWriter  : ", e);
			}
		}
		return remarks;
	}

	// To do for remove last comma from file and then append string
//	private void appendWordToEnglishFile(String word) {
//	    log.info("Inside appendWordToEnglishFile() :");
//
//	    try {
//	        String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/English.txt";
//	        FileWriter fw = new FileWriter(filePath, true);
//	        BufferedWriter bw = new BufferedWriter(fw);
//
//	        // Check if the file is empty
//	        File file = new File(filePath);
//	        boolean fileEmpty = file.length() == 0;
//
//	        // If the file is not empty, check the last character
//	        if (!fileEmpty) {
//	            RandomAccessFile raf = new RandomAccessFile(file, "rw");
//	            raf.seek(raf.length() - 1);
//	            int lastChar = raf.read();
//	            raf.close();
//	            if (lastChar != ',') {
//	                bw.write(",");
//	            }
//	        }
//
//	        bw.write(word);
//	        bw.close();
//	        fw.close();
//	        log.info("Word appended in to file English.txt : " + word);
//	    } catch (IOException e) {
//	        log.error("Error while appending word to file in appendWordToEnglishFile :", e);
//	    }
//	}

}
