package com.patterns;


public class PatternTenth {

    public static void main(String[] args) {
        int count = 1;  // Start from 1
        int n = 5;      // 5x5 pattern

        for (int i = 0; i < n; i++) {  // Loop over rows

            if (i % 2 == 0) {
                // Even row: Left to Right
                for (int j = 0; j < n; j++) {
                    System.out.print(count++ + " ");
                }
            } else {
                // Odd row: Right to Left
                int temp = count + n - 1;
                for (int j = temp; j >= count; j--) {
                    System.out.print(j + " ");
                }
                count = temp + 1;  // Update count for next row
            }

            System.out.println();  // Move to next row
        }
    }
}
