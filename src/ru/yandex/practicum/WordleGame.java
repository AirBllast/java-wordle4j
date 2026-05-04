package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.*;

public class WordleGame {

    private String answer;
    private int steps;
    private final WordleDictionary dictionary;
    private final PrintWriter logger;
    public List<String> possibleWordsDictionary = new ArrayList<>();

    public WordleGame(int steps, WordleDictionary dictionary, PrintWriter logger) {
        this.steps = steps;
        this.dictionary = dictionary;
        this.logger = logger;
    }

    public void play(String selectedWord) {
        try {
            checkAnswer(answer);
            if (!dictionary.checkDictionaryContainsAnswer(answer)) {
                return;
            }
            steps--;
            String clue = compareWords(selectedWord, answer);
            System.out.println(clue);
            logger.println(clue);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    public String compareWords(String selectedWord, String answer) {
        StringBuilder clue = new StringBuilder();
        for (int i = 0; i < answer.length(); i++) {
            if (selectedWord.charAt(i) == answer.charAt(i)) {
                clue.append('+');
            } else if (selectedWord.contains(String.valueOf(answer.charAt(i)))) {
                clue.append('^');
            } else {
                clue.append('-');
            }
        }
        return clue.toString();
    }

    private boolean compareWordWithClue(String word, String answer, String clue) {
        for (int i = 0; i < 5; i++) {
            char condition = clue.charAt(i);
            char answerChar = answer.charAt(i);
            if (condition == '+') {
                if (word.charAt(i) != answerChar) {
                    return false;
                }
            } else if (condition == '^') {
                if (!word.contains(String.valueOf(answerChar)) || word.charAt(i) == answerChar) {
                    return false;
                }
            } else if (condition == '-') {
                if (word.contains(String.valueOf(answerChar))) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkAnswer(String answer) throws InvalidInputException {

        if (answer.length() != 5) {
            throw new InvalidInputException("Ответ должен быть из 5 букв");
        }

        for (char c : answer.toCharArray()) {
            if (!(c >= 'а' && c <= 'я')) {
                throw new InvalidInputException("Ответ должен быть на русском языке");
            }
        }
        return true;
    }

    public List<String> possibleWordsDictionaryBaseOnSelectedWord(String selectedWord) {
        possibleWordsDictionary.clear();
        Set<Character> whiteSet = new HashSet<>();
        for (char c : selectedWord.toCharArray()) {
            whiteSet.add(c);
        }
        for (String word : dictionary.getWords()) {
            boolean found = false;
            for (char c : word.toCharArray()) {
                if (whiteSet.contains(c)) {
                    found = true;
                    break;
                }
            }
            if (found) {
                possibleWordsDictionary.add(word);
            }
        }
        return possibleWordsDictionary;
    }

    public void possibleWordsDictionaryBaseOnAnswers(String selectedWord) {
        Iterator<String> iterator = possibleWordsDictionary.iterator();
        String clue = compareWords(selectedWord, this.answer);
        while (iterator.hasNext()) {
            String word = iterator.next();

            if (!compareWordWithClue(word, this.answer, clue)) {
                iterator.remove();
            }
        }

    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }
}
