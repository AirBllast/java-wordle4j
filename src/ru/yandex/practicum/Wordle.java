package ru.yandex.practicum;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import java.util.Random;


public class Wordle {

    public static void main(String[] args) throws IOException {

        String answer;
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        String gameLogFile = "gameLog.log";

        try (PrintWriter logger = new PrintWriter(new FileWriter(gameLogFile, StandardCharsets.UTF_8, true))) {

            WordleDictionary dictionary = WordleDictionaryLoader.readWordsFromFile("words_ru.txt", logger);
            WordleGame wg = new WordleGame(5, dictionary, logger);
            String selectedWord = dictionary.getWords().get(random.nextInt(dictionary.getWords().size()));
            List<String> possibleWordsDictionary = wg.possibleWordsDictionaryBaseOnSelectedWord(selectedWord);

            System.out.println("Добро пожаловать в игру");
           // System.out.println(selectedWord);
            logger.println("-----------------");
            logger.println("<<<<НОВАЯ ИГРА>>>>");
            logger.println("Загаданное слово:");
            logger.println(selectedWord);

            while (true) {
                System.out.println("Введите слово из 5 букв");
                System.out.println("Осталось попыток: " + wg.getSteps());
                logger.println("№ хода: " + (6 - wg.getSteps()));
                try {
                    answer = sc.nextLine().toLowerCase().trim().replace("ё", "е");

                    if (answer.isBlank()) {
                        String randomWord = possibleWordsDictionary.get(random.nextInt(possibleWordsDictionary.size()));
                        wg.setAnswer(randomWord);
                        System.out.println(randomWord + " - подсказка");
                        logger.println(randomWord + " - подсказка");
                    } else {
                        wg.setAnswer(answer);
                        logger.println(answer);
                    }
                    wg.play(selectedWord);
                    wg.possibleWordsDictionaryBaseOnAnswers(selectedWord);

                } catch (WordleException e) {
                    System.out.println(e.getMessage());
                }

                if (selectedWord.equals(wg.getAnswer())) {
                    System.out.println("УРА! Это правильный ответ!");
                    logger.println("Конец игры: правильный ответ");
                    break;
                }
                if (wg.getSteps() == 0) {
                    System.out.println("Закончились попытки");
                    logger.println("Конец игры: Закончились попытки");
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
