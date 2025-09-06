package com.StringProblems;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentCharacter {

	public static void main(String[] args) {

		String str = "Success";

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		int count = 1;
		
		for (int i = 0; i < str.length(); i++) {

			for (int j = 1; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {

				}
			}
		}
	}

}
