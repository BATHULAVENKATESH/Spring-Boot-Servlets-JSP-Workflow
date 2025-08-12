package com.Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserMain {
	
		    public static String[] findCommonGroceries(int n1, int n2, int n3, String[] l1, String[] l2, String[] l3) {
		        Map<String, Integer> itemCounts = new HashMap<>();

		        // Count occurrences of each item in all lists
		        for (String item : l1) {
		            itemCounts.put(item, itemCounts.getOrDefault(item, 0) + 1);
		        }
		        for (String item : l2) {
		            itemCounts.put(item, itemCounts.getOrDefault(item, 0) + 1);
		        }
		        for (String item : l3) {
		            itemCounts.put(item, itemCounts.getOrDefault(item, 0) + 1);
		        }

		        List<String> commonItems = new ArrayList<>();
		        // Find items that appear in at least two lists
		        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
		            if (entry.getValue() >= 2) {
		                commonItems.add(entry.getKey());
		            }
		        }

		        // Handle the case where no items were bought
		        if (commonItems.isEmpty()) {
		            return new String[]{"-1"};
		        }

		        // Sort the common items in ascending order
		        Collections.sort(commonItems);

		        // Convert the list to a string array
		        return commonItems.toArray(new String[0]);
		    }

		    public static void main(String[] args) {
		        // Example 1 (from the image)
		        int n1 = 3;
		        int n2 = 4;
		        int n3 = 5;
		        String[] l1 = {"A", "B", "C"};
		        String[] l2 = {"B", "C", "D", "E"};
		        String[] l3 = {"B", "C", "D", "E", "F"};

		        String[] result1 = findCommonGroceries(n1, n2, n3, l1, l2, l3);
		        System.out.println(Arrays.toString(result1)); // Output: [B, C, D, E]

		        // Example 2 (from the image)
		        int n4 = 3;
		        int n5 = 3;
		        int n6 = 4;
		        String[] l4 = {"A", "S", "U"};
		        String[] l5 = {"A", "S", "U"};
		        String[] l6 = {"A", "S", "U", "S"};

		        String[] result2 = findCommonGroceries(n4, n5, n6, l4, l5, l6);
		        System.out.println(Arrays.toString(result2)); // Output: [A, S, U]
		    }
		}
