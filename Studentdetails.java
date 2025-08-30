package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Studentdetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Student name :");
		String sname = scanner.next();
		System.out.println("Enter rollNumber :");
		int sno = scanner.nextInt();
		System.out.println("Enter Age :");
		int age = scanner.nextInt();
		System.out.println("Enter Grade :");
		char grade = scanner.next().charAt(0);
		
		System.out.println("Name : " + sname);
		System.out.println("rollNumber : " + sno);
		System.out.println("Age : " + age);
		System.out.println("grade : " + grade);

	}

}
