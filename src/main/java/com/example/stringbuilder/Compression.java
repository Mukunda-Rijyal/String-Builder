package com.example.stringbuilder;

import java.util.Scanner;

public class Compression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        if (input.isEmpty()) {
            System.out.println("Compressed string: ");
            return;
        }

        StringBuilder compressed = new StringBuilder();

        int count = 1; 
        for (int i = 0; i < input.length(); i++) {
            
            if (i + 1 < input.length() && input.charAt(i) == input.charAt(i + 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i));
                if (count > 1) {
                    compressed.append(count); 
                }
                count = 1; 
            }
        }

        System.out.println("Compressed string: " + compressed.toString());
        scanner.close();
    }
}
