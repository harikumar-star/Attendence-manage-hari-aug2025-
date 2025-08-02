package com.attendence;

import java.util.Random;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random random = new Random();
		int randomNumber = random.nextInt(3) + 100;
		System.out.println("Random number (100-102): " + randomNumber);

	}
}