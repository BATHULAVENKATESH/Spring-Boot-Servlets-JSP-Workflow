
package com.ArrayDataStructure;
/*
import java.util.HashMap;
import java.util.Map;

public class MaxFromRIght {

	    public static void main(String[] args) {
	        String roman = "MCMXCIV";  // Example: 1994
	        int result = romanToInt(roman);
	        System.out.println("Integer value: " + result);
	    }

	    public static int romanToInt(String s) {
	        // Map of Roman numerals to integer values
	        Map<Character, Integer> map = new HashMap<>();
	        map.put('I', 1);
	        map.put('V', 5);
	        map.put('X', 10);
	        map.put('L', 50);
	        map.put('C', 100);
	        map.put('D', 500);
	        map.put('M', 1000);

	        int result = 0;
	        int prevValue = 0;

	        // Traverse from right to left
	        for (int i = s.length() - 1; i >= 0; i--) {
	            int current = map.get(s.charAt(i));

	            // If current is less than previous, subtract it (like IV = 5 - 1)
	            if (current < prevValue) {
	                result -= current;
	            } else {
	                result += current;
	            }

	            prevValue = current;
	        }

	        return result;
	    }
	}


// ----------------------------------------------------------------------------
*/






















