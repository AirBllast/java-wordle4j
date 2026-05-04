package ru.yandex.practicum;

import java.util.List;

public class WordleDictionary {

    private final List<String> words;

    public WordleDictionary(List<String> words) {
        this.words = words;
    }

    public List<String> getWords() {
        return words;
    }

    public boolean checkDictionaryContainsAnswer(String answer) throws WordNotFoundException {
        boolean found = false;
        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).equals(answer)) {
                found = true;
                break;
            }
        }
        if (!found) {
            throw new WordNotFoundException("Такого слова нет в словаре. Попробуйте еще раз");
        }
        return found;
    }
}
