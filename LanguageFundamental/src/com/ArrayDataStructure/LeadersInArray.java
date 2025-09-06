package com.ArrayDataStructure;

public class LeadersInArray {

	// Time Complexity 0(n square)

	/*
	 * static void leaders(int[] array, int n) {
	 * 
	 * for (int i = 0; i < n; i++) {
	 * 
	 * boolean flag = false;
	 * 
	 * for (int j = i + 1; j < n; j++) {
	 * 
	 * if (array[i] <= array[j]) {
	 * 
	 * flag = true;
	 * 
	 * break;
	 * 
	 * } }
	 * 
	 * if (flag == false) {
	 * 
	 * System.out.print(array[i]);
	 * 
	 * } }
	 * 
	 * }
	 */

	/*
	 * ............................................................................. */
	
	//Time Complexity is 0(n)

	static void leadersEfficientWay(int array[], int n) {

		int current_leader = array[n - 1];

		System.out.print(current_leader);

		for (int i = n - 2; i >= 1; i--) {

			if (array[n - 2] > current_leader) {

				current_leader = array[i];

				System.out.print(current_leader);

			}

		}

	}

	public static void main(String[] args) {

		int array[] = { 1, 5, 4 };

		int n = array.length;

		leadersEfficientWay(array, n);

	}

}
