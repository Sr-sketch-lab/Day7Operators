package com.codegnan.javafundamentals;

import java.util.Scanner;

public class GradeMarks {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Marks:");
		int marks=scanner.nextInt();
	char grade= (marks>=90)? 'O':(marks>=80)?'S':(marks>=70)?'A':(marks>=60)?'B':(marks>=50)?'C':(marks>=35)?'D':'F';
		System.out.println("Grade is:" +grade);
		scanner.close();
	}

}
