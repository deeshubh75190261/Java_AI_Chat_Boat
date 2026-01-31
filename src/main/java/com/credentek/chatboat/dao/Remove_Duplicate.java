package com.credentek.chatboat.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Remove_Duplicate {

	public static void main(String[] args) {

		Map<String, String> kannadMapWords = new HashMap<String, String>();

		System.out.println("Inside removeDuplicatesFromKannadMapFile() :");

		String filePath = "";
		String remarks = "Success";
		try {
			filePath = "/home/credentek/Deepak/AI_Model/Language_Files/KannadMap.txt";
			FileInputStream fis = new FileInputStream(filePath);
			InputStreamReader isr = new InputStreamReader(fis);
			BufferedReader br = new BufferedReader(isr);

			String line;
//			while ((line = br.readLine()) != null) {
//				String[] values = line.split(",");
//				int i = 0, j = 0, k = 0;
//				for (String value : values) {
//					i++;
//					if (!value.isEmpty()) {
//						j++;
//						String word = value.trim();
//						String[] entry = word.split("=");
//						if (!kannadMapWords.containsKey(entry[0])) {
//							k++;
//							System.out.println(entry[0] + " " + entry[1]);
//							kannadMapWords.put(entry[0], entry[1]);
//						} else {
//							System.out.println("Duplicate word found in KannadMap.Txt : " + word);
//						}
//					}
//				}
//				System.out.println("iiiiiiiiii " + i);
//				System.out.println("jjjjjjjjjjjj " + j);
//				System.out.println("kkkkkkkkkkkk " + k);
//			}

			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				int i = 0;
				for (String value : values) {
					if (!value.isEmpty()) {
						String word = value.trim();
						String[] entry = word.split("=");
						System.out.println(entry[0] + "=" + entry[1]);
						i++;
						if (!kannadMapWords.containsKey(entry[0])) {
							kannadMapWords.put(entry[0], entry[1]);
						} else {
//							System.out.println("Duplicate word found in KannadMap.Txt : " + word);
						}
					}
				}
				System.out.println("============== " + i);
			}

		} catch (IOException e) {
			remarks = "Error";
			System.out.println("Error In : removeDuplicatesFromKannadMapFile in BufferedReader : ");
		}

		System.out.println(remarks);

//		try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
//			for (Map.Entry<String, String> entry : kannadMapWords.entrySet()) {
//				bw.write(entry.toString());
//				bw.write(",");
//			}
//		} catch (IOException e) {
//			remarks = "Error";
//			System.out.println("Error In : removeDuplicatesFromKannadMapFile in BufferedWriter  : ");
//		}
//		return remarks;

	}

}
