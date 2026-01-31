package com.credentek.chatboat.dao;
import java.util.HashMap;
import java.util.Map;

public class MarathiToEnglish {


	    // Create a mapping of Marathi characters to phonetic English
	    private static final Map<String, String> marathiToPhoneticMap = new HashMap<>();
	    private static final Map<String, String> marathiToPhoneticMapMatra = new HashMap<>();

	    static {
	        // Fill the map with some common Marathi characters and their phonetic English equivalents

	        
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
	        marathiToPhoneticMap.put("ज्ञ", "jn");
	        marathiToPhoneticMap.put("ऋ", "ru");

	        // More conjuncts and combinations as necessary
	        marathiToPhoneticMap.put("त्त", "tt");
	        marathiToPhoneticMap.put("क्क", "kk");
	        marathiToPhoneticMap.put("ल्ल", "ll");
	        marathiToPhoneticMap.put("प्र", "pr");
	        marathiToPhoneticMap.put("इं", "in");
	        marathiToPhoneticMap.put("ऱ", "r");
	        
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
	        marathiToPhoneticMapMatra.put("अ", "a");		// 'a' will be appended at the end anyway
	        marathiToPhoneticMapMatra.put("आ", "a");    // 'a' will be appended at the end anyway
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
					i++; // Skip next character as it is part of the conjunct
					appendA = true;
					continue;
				} else {
					String phoneticChar = marathiToPhoneticMap.get(currentChar);
					String phoneticCharMatra = marathiToPhoneticMapMatra.get(currentChar);
					if (phoneticChar != null) {
						phoneticSentence.append(phoneticChar);
						appendA = true;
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
				phoneticSentence.append("a");
			}

		}

		return phoneticSentence.toString();
	}



    public static void main(String[] args) {
      // String marathiSentence = "पंतप्रधान नरेंद्र मोदी सतत आपल्या भाषणांमध्ये या गोष्टीचा उल्लेख करीत आहे की, इंडिया युतीचे एक विभाजित घर आहे. ज्यामध्ये अनेक नेता आणि नारे आहेत. पंतप्रधान पदासाठी एकमेकांवर टीकास्त्र सोडले जात आहे. "; // Example Marathi sentence
        String marathiSentence = "जागा वाटपाचा विचार तुम्ही घेऊ नका, जागा वाटप हे योग्य वेळी होईल, असेही उद्धव ठाकरे यांनी शिवसैनिकांना सांगितले आहे. तर राज्यात महाविकास आघाडी मजबूत करण्यासाठी आता तुम्ही कामाला लागा, असे आदेशही उद्धव ठाकरे यांनी आपल्या शिवसैनिकांनी दिले आहेत."; // Example Marathi sentence

        //String marathiSentence = "टीकास्त्र सोडले"; // Example Marathi sentence
        String phoneticEnglish = convertToPhoneticEnglish(marathiSentence);
		String[] finalPhoneticEnglish = phoneticEnglish.split(",");

		StringBuffer sb = new StringBuffer();
		for (String str : finalPhoneticEnglish) {
			str = str.replace(".", "").trim();
			if (!str.isEmpty()) {
				sb.append(str).append(",");
			}
		}
		System.out.println("\nPhonetic English    : " + phoneticEnglish + "\n");

		System.out.println("New Phonetic English: " + sb);
		
    }
}
