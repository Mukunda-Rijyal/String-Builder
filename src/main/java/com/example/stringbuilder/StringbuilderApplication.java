package com.example.stringbuilder;

import java.util.Scanner;

class BuildingOfString {

	void addCommaandreplaceit() {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter for number: ");
		int number = scanner.nextInt();
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < number; i++) {
			sb.append(i + 1);
			sb.append(",");
		}
		sb.setLength(sb.length() - 1);
		System.out.print(sb.toString());

		System.out.println("\nAfter replacing comma with hyphen:");

		sb = new StringBuilder(sb.toString().replace(",", "-"));
		System.out.print(sb.toString());

		scanner.close();

	}

	
}



public class StringbuilderApplication {

	public static void main(String[] args) {

		BuildingOfString buildingOfString = new BuildingOfString();
		buildingOfString.addCommaandreplaceit();

	}

}

