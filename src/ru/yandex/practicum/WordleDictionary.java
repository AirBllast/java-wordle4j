package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.List;

public class WordleDictionary {

    private List<String> words;
    private PrintWriter logger;

    public WordleDictionary(List<String> words, PrintWriter logger) {
        this.words = words;
        this.logger = logger;
    }

    public List<String> getWords() {
        return words;
    }

    public boolean checkDictionaryContainsAnswer(String answer) throws WordNotFoundException {
        boolean found = false;
        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).equals(answer)) {
                found = true;
            }
        }
        if (!found) {
            throw new WordNotFoundException("Такого слова нет в словаре. Попробуйте еще раз");
        }
        return found;
    }
}
