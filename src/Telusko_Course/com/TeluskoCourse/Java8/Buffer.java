package com.TeluskoCourse.Java8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Buffer {
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		int num = 0;
		try(BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));) {
			
			num = Integer.parseInt(buffer.readLine());
			System.out.println(num);
		}
	}
}
