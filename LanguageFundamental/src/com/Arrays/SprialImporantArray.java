package com.Arrays;

public class SprialImporantArray {

	public static void main(String[] args) {


		    public static void main(String[] args) {
		        int n = 5;
		        int[][] matrix = new int[n][n];

		        int top = 0, bottom = n - 1;
		        int left = 0, right = n - 1;
		        int num = 1;

		        while (top <= bottom && left <= right) {
		            // Fill top row (left to right)
		            for (int i = left; i <= right; i++) {
		                matrix[top][i] = num++;
		            }
		            top++;

		            // Fill right column (top to bottom)
		            for (int i = top; i <= bottom; i++) {
		                matrix[i][right] = num++;
		            }
		            right--;

		            // Fill bottom row (right to left)
		            for (int i = right; i >= left; i--) {
		                matrix[bottom][i] = num++;
		            }
		            bottom--;

		            // Fill left column (bottom to top)
		            for (int i = bottom; i >= top; i--) {
		                matrix[i][left] = num++;
		            }
		            left++;
		        }

		        // Print the spiral matrix
		        for (int[] row : matrix) {
		            for (int val : row) {
		                System.out.printf("%-3d ", val); // formatted spacing
		            }
		            System.out.println();
		        }
		    }
		}
		
	}

}
