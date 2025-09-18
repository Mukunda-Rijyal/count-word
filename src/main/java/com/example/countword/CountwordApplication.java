package com.example.countword;

import java.util.Scanner;

public class CountwordApplication {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter a sentence:");
		String input = scanner.nextLine();

		String[] words = input.trim().split("\\s+");
		
		System.out.println("Number of words: " + words.length);
		scanner.close();
	}

}