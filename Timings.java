package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Timings {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter time in 24hrs format:");
		int time=scanner.nextInt();
		String greating=(time>=5&&time<=12)?"Good Morning" : (time>=12&&time<=17)?"Good Afternoon" : (time>=17&&time<=22)?"Good Evening":"Good Night";
		System.out.println("time is :" +time+ "and Wish :" +greating);
		scanner.close();
	}

}
