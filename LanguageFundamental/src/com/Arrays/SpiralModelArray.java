package com.Arrays;

public class SpiralModelArray {

	public static void main(String[] args) {

		int[][] matrix = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };

		int rows = matrix.length;
		int cols = matrix[0].length;

		int top = 0;
		int bottom = rows - 1;
		int left = 0;
		int right = cols - 1;

		while (top <= bottom && left <= right) {
			// 1. Traverse top row (left to right)
			
			for (int i = left; i <= right; i++) {
				System.out.print(matrix[top][i] + " ");
			}
			top++;

			// 2. Traverse right column (top to bottom)
			for (int i = top; i <= bottom; i++) {
				System.out.print(matrix[i][right] + " ");
			}
			right--;

			// 3. Traverse bottom row (right to left)
			if (top <= bottom) {
				for (int i = right; i >= left; i--) {
					System.out.print(matrix[bottom][i] + " ");
				}
			   bottom--;
			}
			

			// 4. Traverse left column (bottom to top)
			if (left <= right) {
				for (int i = bottom; i >= top; i--) {
					System.out.print(matrix[i][left] + " ");
				}
				left++;
			}
		}
	}
}

















