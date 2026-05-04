package ru.yandex.practicum;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WordleDictionaryLoader {

    public static WordleDictionary readWordsFromFile(String fileName, PrintWriter log) {
        String line;
        List<String> words = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            while ((line = bufferedReader.readLine()) != null) {
                if (!line.isBlank() && line.length() == 5) {
                    words.add(line.toLowerCase().trim().replace('ё', 'е'));
                }
            }
        } catch (IOException e) {
            System.out.println("Произошла ошибка во время чтения файла.");
        }
        if (words.isEmpty()) {
            throw new DictionaryEmptyException(fileName + " - пуст");
        }

        return new WordleDictionary(words);
    }
}
