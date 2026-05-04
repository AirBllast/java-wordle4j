package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleTest {

    private WordleGame wg;
    private PrintWriter logger;
    private WordleDictionary dictionary;

    @BeforeEach
    void setUp() {
        logger = new PrintWriter(System.out, true);
        dictionary = WordleDictionaryLoader.readWordsFromFile("words_ru.txt", logger);
        wg = new WordleGame(5, dictionary, logger);
    }

    @Test
    void shouldCheckDictionaryIsNotEmpty() {

        List<String> possibleWordsDictionary = wg.possibleWordsDictionaryBaseOnSelectedWord("герой");

        assertFalse(dictionary.getWords().isEmpty());
        assertFalse(possibleWordsDictionary.isEmpty());
    }

    @Test
    void shouldReturnTrueCheckDictionaryContainsAnswer() {

        assertTrue(dictionary.checkDictionaryContainsAnswer("гонец"));
    }

    @Test
    void shouldDictionaryChangeAfterGetAnswer() {

        wg.possibleWordsDictionaryBaseOnSelectedWord("герой");
        int size1 = wg.possibleWordsDictionary.size();
        wg.setAnswer("гроза");
        wg.possibleWordsDictionaryBaseOnAnswers("герой");
        int size2 = wg.possibleWordsDictionary.size();

        assertTrue(size1 > size2);
    }

    @Test
    void shouldBeCorrectClue() {

        String clue = wg.compareWords("герой", "гроза");
        assertEquals("+^^--", clue);

        clue = wg.compareWords("герой", "сатин");
        assertEquals("-----", clue);

        clue = wg.compareWords("герой", "герой");
        assertEquals("+++++", clue);

        clue = wg.compareWords("автор", "товар");
        assertEquals("^^^^+", clue);
    }

    @Test
    void shouldBeOnlyFiveLettersWordsInDictionary() {

        int max = 0;
        for (String word : dictionary.getWords()) {
            if (word.length() > max) {
                max = word.length();
            }
        }
        assertEquals(5, max);
    }

    @Test
    void shouldCorrectCountStepsWhenPlayWithExceptions() {

        wg.setAnswer("гроза");
        wg.play("герой");

        assertEquals(4, wg.getSteps());

        try {
            wg.setAnswer("гром");
            wg.play("герой");
        } catch (InvalidInputException e) {

        }
        assertEquals(4, wg.getSteps());

        try {
            wg.setAnswer("drama");
            wg.play("герой");
        } catch (InvalidInputException e) {

        }
        assertEquals(4, wg.getSteps());

        try {
            wg.setAnswer("ыыыыы");
            wg.play("герой");
        } catch (WordNotFoundException e) {

        }
        assertEquals(4, wg.getSteps());

    }

}
