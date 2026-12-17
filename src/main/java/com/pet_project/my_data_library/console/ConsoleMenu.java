package com.pet_project.my_data_library.console;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConsoleMenu implements CommandLineRunner {

    @Autowired
    private BooksMenu booksMenu;
    @Autowired
    private FilmsMenu filmsMenu;
    @Autowired
    private MangaMenu mangaMenu;
    @Autowired
    private ConsoleReader consoleReader;
    @Autowired
    private GameMenu gameMenu;

    @Override
    public void run(String[] args) {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = consoleReader.readInt();

            switch (choice) {
                case 1 -> booksMenu.menu();
                case 2 -> filmsMenu.menu();
                case 3 -> mangaMenu.menu();
                case 4 -> gameMenu.menu();
                case 0 -> running = false;
                default -> System.out.println("Incorrect choice, please try again.\n");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("""
                === Main menu ===
                1. Books
                2. Films
                3. Manga
                4. Games
                0. Exit
                """);
    }


}
