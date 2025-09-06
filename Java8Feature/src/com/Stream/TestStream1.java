package com.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l = Arrays.asList(2, 6, 7, 5, 2, 5, 0, 7, 3, 67, 89, 30, 12, 4, 5);

		List<Integer> u1 = l.stream().filter(i -> i % 2 == 0).sorted().collect(Collectors.toList());

		System.out.println(u1);

	}

}
