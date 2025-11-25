package com.mycompany.englishtranslator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EnglishTranslator translator = new EnglishTranslator();

        System.out.println("--- English to Ukrainian Translator (Latin Output) ---");

        translator.addWord("I", "ya");
        translator.addWord("love", "lyublyu");
        translator.addWord("java", "java");
        translator.addWord("programming", "programuvannya");
        translator.addWord("is", "ye");
        translator.addWord("great", "chudovo");

        System.out.println("Do you want to add new words to dictionary? (yes/no):");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            while (true) {
                System.out.println("Enter English word (or 'stop' to finish adding):");
                String eng = scanner.nextLine();
                if (eng.equalsIgnoreCase("stop")) break;

                System.out.println("Enter translation (Latin letters):");
                String ukr = scanner.nextLine();

                translator.addWord(eng, ukr);
                System.out.println("Word pair added!");
            }
        }

        System.out.println("------------------------------------------------");
        
        while (true) {
            System.out.println("Enter phrase to translate (or 'exit' to quit):");
            String inputPhrase = scanner.nextLine();

            if (inputPhrase.equalsIgnoreCase("exit")) {
                break;
            }

            String result = translator.translatePhrase(inputPhrase);
            System.out.println("Translation: " + result);
            System.out.println("---");
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}