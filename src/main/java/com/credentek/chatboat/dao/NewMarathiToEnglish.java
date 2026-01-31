
package com.credentek.chatboat.dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NewMarathiToEnglish {

	// Create a mapping of Marathi characters to phonetic English
	private static final Map<String, String> marathiToPhoneticMap = new HashMap<>();
	private static final Map<String, String> marathiToPhoneticMapMatra = new HashMap<>();

	static {
		// Fill the map with some common Marathi characters and their phonetic English
		// equivalents

		marathiToPhoneticMap.put("क", "k");
		marathiToPhoneticMap.put("ख", "kh");
		marathiToPhoneticMap.put("ग", "g");
		marathiToPhoneticMap.put("घ", "gh");
		marathiToPhoneticMap.put("च", "ch");
		marathiToPhoneticMap.put("छ", "chh");
		marathiToPhoneticMap.put("ज", "j");
		marathiToPhoneticMap.put("झ", "jh");
		marathiToPhoneticMap.put("ट", "t");
		marathiToPhoneticMap.put("ठ", "th");
		marathiToPhoneticMap.put("ड", "d");
		marathiToPhoneticMap.put("ढ", "dh");
		marathiToPhoneticMap.put("त", "t");
		marathiToPhoneticMap.put("थ", "th");
		marathiToPhoneticMap.put("द", "d");
		marathiToPhoneticMap.put("ध", "dh");
		marathiToPhoneticMap.put("न", "n");
		marathiToPhoneticMap.put("प", "p");
		marathiToPhoneticMap.put("फ", "ph");
		marathiToPhoneticMap.put("ब", "b");
		marathiToPhoneticMap.put("भ", "bh");
		marathiToPhoneticMap.put("म", "m");
		marathiToPhoneticMap.put("य", "y");
		marathiToPhoneticMap.put("र", "r");
		marathiToPhoneticMap.put("ल", "l");
		marathiToPhoneticMap.put("व", "v");
		marathiToPhoneticMap.put("श", "sh");
		marathiToPhoneticMap.put("ष", "sh");
		marathiToPhoneticMap.put("स", "s");
		marathiToPhoneticMap.put("ह", "h");
		marathiToPhoneticMap.put("ळ", "l");
		marathiToPhoneticMap.put("ण", "n");

		// Conjunct consonants
		marathiToPhoneticMap.put("क्ष", "ksh");
		marathiToPhoneticMap.put("त्र", "tra");
		marathiToPhoneticMap.put("ज्ञ", "dn");
		marathiToPhoneticMap.put("ऋ", "ru");

		// More conjuncts and combinations as necessary
		marathiToPhoneticMap.put("त्त", "tt");
		marathiToPhoneticMap.put("क्क", "kk");
		marathiToPhoneticMap.put("ल्ल", "ll");
		marathiToPhoneticMap.put("प्र", "pr");
		marathiToPhoneticMap.put("इं", "in");
		marathiToPhoneticMap.put("ऱ", "r");
		marathiToPhoneticMap.put("कॉ", "co");

		marathiToPhoneticMapMatra.put("ॅ", "a");
		marathiToPhoneticMapMatra.put("ं", "an");
		marathiToPhoneticMapMatra.put("ः", "h");
		marathiToPhoneticMapMatra.put("ऽ", "'");
		marathiToPhoneticMapMatra.put("्", ""); // Halant
		marathiToPhoneticMapMatra.put("ा", "a");
		marathiToPhoneticMapMatra.put("ि", "i");
		marathiToPhoneticMapMatra.put("ु", "u");
		marathiToPhoneticMapMatra.put("ॊ", "o");
		marathiToPhoneticMapMatra.put("ॆ", "e");
		marathiToPhoneticMapMatra.put("ञ", "tra");
		marathiToPhoneticMapMatra.put("े", "e");
		marathiToPhoneticMapMatra.put("ृ", "ru");
		marathiToPhoneticMapMatra.put("ै", "ai");
		marathiToPhoneticMapMatra.put("ू", "u");
		marathiToPhoneticMapMatra.put("ी", "ee");
		marathiToPhoneticMapMatra.put("ो", "o");
		marathiToPhoneticMapMatra.put("ॄ", "ru");
		marathiToPhoneticMapMatra.put("़", "n");
		marathiToPhoneticMapMatra.put("ौ", "au");
		marathiToPhoneticMapMatra.put("अ", "a"); // 'a' will be appended at the end anyway
		marathiToPhoneticMapMatra.put("आ", "a"); // 'a' will be appended at the end anyway
		marathiToPhoneticMapMatra.put("इ", "i");
		marathiToPhoneticMapMatra.put("ई", "ee");
		marathiToPhoneticMapMatra.put("उ", "u");
		marathiToPhoneticMapMatra.put("ऊ", "oo");
		marathiToPhoneticMapMatra.put("ए", "e");
		marathiToPhoneticMapMatra.put("ऐ", "ai");
		marathiToPhoneticMapMatra.put("ओ", "o");
		marathiToPhoneticMapMatra.put("औ", "au");
		marathiToPhoneticMapMatra.put(" ", ",");
		marathiToPhoneticMapMatra.put("ँ", "on");

		// Add more mappings as necessary
	}

	// Function to convert Marathi sentence to Phonetic English
	public static String convertToPhoneticEnglish(String marathiSentence) {
		StringBuilder phoneticSentence = new StringBuilder();

		for (int i = 0; i < marathiSentence.length(); i++) {
			boolean appendA = false;
			String currentChar = String.valueOf(marathiSentence.charAt(i));

			// Handle conjunct consonants (two characters lookahead)
			if (i + 1 < marathiSentence.length()) {
				String nextChar = String.valueOf(marathiSentence.charAt(i + 1));
				String conjunct = currentChar + nextChar;

				if (marathiToPhoneticMap.containsKey(conjunct)) {
					phoneticSentence.append(marathiToPhoneticMap.get(conjunct));
					i++;
					// Skip next character as it is part of the conjunct
					appendA = true;
					continue;
				} else {
					String phoneticChar = marathiToPhoneticMap.get(currentChar);
					String phoneticCharMatra = marathiToPhoneticMapMatra.get(currentChar);

					if (phoneticChar != null) {
						phoneticSentence.append(phoneticChar);
						appendA = true;
//						if (phoneticChar.charAt(phoneticChar.length() - 1) != 'a') {
//							appendA = false;
//						}

					} else if (phoneticCharMatra != null) {
						phoneticSentence.append(phoneticCharMatra);
					} else {
						phoneticSentence.append(currentChar);
					}

					if (marathiToPhoneticMapMatra.containsKey(nextChar)) {
						phoneticSentence.append(marathiToPhoneticMapMatra.get(nextChar));
						i++; // Skip next character as it is part of the conjunct

						continue;
					}

				}

				if (appendA == true) {
					phoneticSentence.append("a");
				}

				// Handle halant (half letter)
				if (currentChar.equals("्")) {
					// Skip the halant, add next consonant without vowel
					continue;
				}
			} else // last letter of word
			{
				String phoneticChar = marathiToPhoneticMap.get(currentChar);
				if (phoneticChar != null) {
					phoneticSentence.append(phoneticChar);
				} else {
					phoneticSentence.append(currentChar); // if character is not in map, keep as it is
				}
				// phoneticSentence.append("a");
			}

		}

		return phoneticSentence.toString();
	}

	public static String addPhoneticMapIntoFile(Map<String, String> phoneticMap) {

		String str = "Success";
		try {

			if (!phoneticMap.isEmpty()) {

				String filePath = "/home/credentek/Deepak/AI_Model/Language_Files/MarathiMap.txt";
				FileWriter fw = new FileWriter(filePath, true);
				BufferedWriter bw = new BufferedWriter(fw);

				for (Map.Entry<String, String> entry : phoneticMap.entrySet()) {
					String phoneticWord = entry.getKey();
					String marathiWord = entry.getValue();
//					System.out.println("Phonetic Word: " + phoneticWord + ", Marathi Word: " + marathiWord);
					bw.write("," + entry);

				}
				// bw.newLine();
				bw.close();
				fw.close();
				str = "Success";
			}
			str = "error";

		} catch (Exception e) {
			str = "error";
			System.out.println(e.toString());

		}
		return str;
	}

	public static List<String> removeCommaFromString(String[] finalPhoneticEnglish) {

		List<String> finalPhoneticEnglishNew = new ArrayList<String>();
		try {
			for (String word : finalPhoneticEnglish) {

				if (!word.isEmpty()) {

					if (word.contains(",") || word.contains(".")) {
						word = word.replaceAll("[.,]", "");
					}
					finalPhoneticEnglishNew.add(word);
				}
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return finalPhoneticEnglishNew;
	}

	public static void main(String[] args) {

		try {
			String marathiSentence = "आफ्रिका ";

			String phoneticEnglish = convertToPhoneticEnglish(marathiSentence);
			String[] finalPhoneticEnglish = phoneticEnglish.split("[,.\\s\\n]+");
			String[] arrMarathiSentence = marathiSentence.split("[,.\\s\\n]+");

			Map<String, String> phoneticMap = new HashMap<>();

			ArrayList<String> newFinalPhoneticEnglish = (ArrayList<String>) removeCommaFromString(finalPhoneticEnglish);
			ArrayList<String> newFinalMarathiSentence = (ArrayList<String>) removeCommaFromString(arrMarathiSentence);

			System.out.println("\n" + newFinalPhoneticEnglish.size() + "   " + newFinalMarathiSentence.size());
			if (newFinalPhoneticEnglish.size() == newFinalMarathiSentence.size()) {

				for (int i = 0; i < newFinalPhoneticEnglish.size(); i++) {
					String phoneticWord = newFinalPhoneticEnglish.get(i).trim().replace(".", "").toLowerCase();
					phoneticWord = phoneticWord.replaceAll("[^a-zA-Z0-9]", "");
//					String marathiWord = newFinalMarathiSentence.get(i);

					if (!newFinalMarathiSentence.get(i).matches("^[^a-zA-Z0-9]*$")) {
						continue;
					}

					if (!phoneticWord.isEmpty() && !phoneticWord.matches("\\d+")) {
						phoneticMap.put(phoneticWord, newFinalMarathiSentence.get(i));
					}
				}
			} else {
				System.out.println("\n\n\n   Your marathi sentence length and phonetic string lengh didn't match");
			}

			System.out.println("\nMarathi Sentence: " + marathiSentence + "\n");
			System.out.println("New Phonetic English: " + phoneticEnglish + "\n");
			System.out.println("New Phonetic Map: " + phoneticMap);

			addPhoneticMapIntoFile(phoneticMap);

		} catch (Exception ex) {
			System.out.println(ex);
		}
	}
}
