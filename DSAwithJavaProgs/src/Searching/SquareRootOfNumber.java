package Searching;

import java.util.Scanner;

public class SquareRootOfNumber {

	static public int sQuareRoot(int x) {

		int ans = -1;

		int low = 1, high = x;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			int mSq = mid * mid;

			if (mSq == x) {

				return mid;

			}

			else if (mSq > x) {

				high = mid - 1;

			} else {

				low = mid + 1;

				ans = mid;
			}

		}

		return ans;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter number");

		int x = sc.nextInt();

		int square = sQuareRoot(x);

		System.out.println(square);

	}

}
