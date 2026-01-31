package com.credentek.chatboat.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class KannadPhoneticTxtRead {

	public static void main(String[] args) {

		try {

			Map<String, String> translations = new HashMap<>();

			String filePath = "/home/credentek/Downloads/Kanada.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split("-");
				if (parts.length == 2) {
					String[] kannadParts = parts[0].split("\\(");
					if (kannadParts.length == 2) {
						String kannadText = kannadParts[0].trim();
						String transliteration = kannadParts[1].replace(")", "").trim();
						String englishMeaning = parts[1].trim();

						translations.put(transliteration, kannadText);
					}
				}

			}
			String filePath1 = "/home/credentek/Downloads/KanadaMap.txt";

			try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath1, true))) {
				for (Map.Entry<String, String> entry : translations.entrySet()) {
					bw.write(entry.getKey() + "=" + entry.getValue() + ",");
				}
				bw.newLine();
			} catch (IOException e) {
				System.out.println(e);
			}

			System.out.println("Success");
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
