package com.StringProblems;

import java.util.HashMap;
import java.util.Map;

/*
public class FindDuplicateCharacters {

	public static void main(String[] args) {

		String str = "Programming";

		StringBuilder strbuil = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {

			for (int j = i + 1; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {

					strbuil.append(str.charAt(i));

				}

			}

		}

		System.out.println(strbuil);

	}

}
*/

//=========================================================================================

public class FindDuplicateCharacters {

	public static void main(String[] args) {
		String str1 = "Programming";

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char ch : str1.toCharArray()) {

			if (map.containsKey(ch)) {

				int count = map.get(ch);

				map.put(ch, count + 1);
			}

			else {

				map.put(ch, 1);
			}

		}

		for (Map.Entry<Character, Integer> values : map.entrySet()) {

			if (values.getValue() > 1) {

				System.out.print(values.getKey() + " ");
			}
		}

	}
}
