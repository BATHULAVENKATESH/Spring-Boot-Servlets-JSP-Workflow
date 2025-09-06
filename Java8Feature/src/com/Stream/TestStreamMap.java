package com.Stream;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class TestStreamMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Set<Integer> s = new HashSet<>();

		s.add(1);
		s.add(2);
		s.add(10);
		s.add(7);
		s.add(7);
		s.add(19);
		s.add(6);

		Set<Integer> s1 = s.stream().map(f -> f * 300).sorted().collect(Collectors.toSet());

		System.out.println(s1);

		Optional<Integer> min = s.stream().min((i1, i2) -> i1.compareTo(i2));
		System.out.println(min);

		Optional<Integer> max = s.stream().max((i1, i2) -> i1.compareTo(i2));

		System.out.println(max);
	}

}
