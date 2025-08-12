package com.StringProblems;

public class FrequencyofCharacters {

	public static void main(String[] args) {

		char c[] = new char[26];
		
		String str ="venkatesh";

		for (int i = 0; i < 26; i++) {

			c[i] = (char) (i + 'a');

		}
		
		int count = 0;
		for(char characters: c) {
			
			for(int i=0;i<str.length();i++) {
				
				if(characters == (str.charAt(i))) {
					
					System.out.println(count+" "+characters);
					
				}
				
			}
			
			
		}

	}

}
