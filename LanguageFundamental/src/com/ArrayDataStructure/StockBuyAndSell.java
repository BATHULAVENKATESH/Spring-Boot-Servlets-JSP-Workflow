package com.ArrayDataStructure;

public class StockBuyAndSell {

	// best complexity

	/*
	 * static int stockbuy(int price[], int n) {
	 * 
	 * int profit = 0;
	 * 
	 * for (int i = 1; i < n; i++) {
	 * 
	 * if (price[i] > price[i - 1]) {
	 * 
	 * profit = profit + (price[i] - price[i - 1]); } }
	 * 
	 * return profit; }
	 */

	/*---------------------------------------------------------------------------------------------------*/

	static void BuyandSel(int array[], int start, int end) {
		
		int current_profit = 0;

		for (int i = start; i < end; i++) {

			for (int j = i + 1; j <= end; j++) {

				if (array[j] > array[i]) {

		//			int current_profit = array[j] - array[i] + BuyandSel(array, start, i - 1)
			//				+ BuyandSel(array, j + 1, end);

				}

			}
			
		}
	

	}

	public static void main(String[] args) {

		int array[] = { 1, 7, 8, 3,8 };


	//	int totalprofit = BuyandSel(array,1,3);

	//	System.out.println(totalprofit);

	}

}
