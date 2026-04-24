package com.set_example;

import java.util.HashSet;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();
		
		s.add(10);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(50);
		
		System.out.println("SET :"+ s);
		
		s.remove(10);
		System.out.println("After removal:" + s);
		
		System.out.println("contains 30?" + s.contains(30));
	}
}
