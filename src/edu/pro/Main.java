package edu.pro;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static String cleanText(String path) throws IOException {
        String content = Files.readString(Paths.get(path), StandardCharsets.ISO_8859_1);
        return content.replaceAll("[^A-Za-z ]", " ")
                .toLowerCase(Locale.ROOT);
    }

    public static void main(String[] args) throws IOException {


        LocalDateTime start = LocalDateTime.now();

        String content = cleanText("src/edu/pro/txt/harry.txt");

        String[] words = content.split("\\s+");

        Map<String, Integer> freqMap = new HashMap<>();

        for (String w : words) {
            if (!w.isEmpty()) {
                freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
            }
        }

        List<Map.Entry<String, Integer>> sorted =
                freqMap.entrySet()
                        .stream()
                        .sorted(Map.Entry.comparingByValue())
                        .toList();

        int size = sorted.size();
        for (int i = size - 1; i >= size - 30; i--) {
            System.out.println(sorted.get(i).getKey() + " " + sorted.get(i).getValue());
        }

        LocalDateTime finish = LocalDateTime.now();

        System.out.println("------");
        System.out.println(ChronoUnit.MILLIS.between(start, finish));

    }
}
