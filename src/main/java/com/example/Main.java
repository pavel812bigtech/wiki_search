package com.example;

import com.example.SearchResult;
import com.example.WikipediaSearch;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WikipediaSearch searchService = new WikipediaSearch();

        while (true) {
            System.out.println("Введите поисковый запрос (или 'выход' для завершения):");
            String query = scanner.nextLine();

            if (query.equalsIgnoreCase("выход")) {
                System.out.println("Программа завершена.");
                break;
            }

            try {
                List<SearchResult> results = searchService.search(query);
                if (results.isEmpty()) {
                    System.out.println("Результаты не найдены.");
                    continue;
                }

                System.out.println("Результаты поиска:");
                for (int i = 0; i < results.size(); i++) {
                    System.out.println((i + 1) + ". " + results.get(i));
                }

                System.out.println("Введите номер статьи для открытия в браузере (или 0 для нового поиска):");
                String input = scanner.nextLine();
                int choice;
                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Некорректный ввод. Пожалуйста, введите число.");
                    continue;
                }

                if (choice == 0) {
                    continue;
                } else if (choice > 0 && choice <= results.size()) {
                    searchService.openArticleInBrowser(results.get(choice - 1).getPageId());
                } else {
                    System.out.println("Некорректный номер статьи.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}