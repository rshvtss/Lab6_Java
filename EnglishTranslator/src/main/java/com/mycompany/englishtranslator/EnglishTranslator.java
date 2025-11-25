package com.mycompany.englishtranslator;

import java.util.HashMap;
import java.util.Map;

class EnglishTranslator {
    private Map<String, String> dictionary;

    public EnglishTranslator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String englishWord, String ukrainianWord) {
        dictionary.put(englishWord.toLowerCase(), ukrainianWord.toLowerCase());
    }

    public String translatePhrase(String phrase) {
        StringBuilder translatedPhrase = new StringBuilder();
        String[] words = phrase.split(" ");

        for (String word : words) {
            String searchKey = word.toLowerCase(); 
            if (dictionary.containsKey(searchKey)) {
                translatedPhrase.append(dictionary.get(searchKey));
            } else {
                translatedPhrase.append(word);
            }
            translatedPhrase.append(" "); 
        }
        return translatedPhrase.toString().trim();
    }
}

