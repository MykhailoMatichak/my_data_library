package com.pet_project.my_data_library.console;


import com.github.freva.asciitable.AsciiTable;
import com.github.freva.asciitable.Column;
import com.pet_project.my_data_library.persistence.entity.Book;
import com.pet_project.my_data_library.persistence.entity.Game;
import com.pet_project.my_data_library.service.BookService;
import com.pet_project.my_data_library.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class GameMenu {
    @Autowired
    private GameService gameService;

    @Autowired
    private ConsoleReader consoleReader;

    public void menu() {
        boolean inSubMenu = true;
        while (inSubMenu) {
            System.out.println("""
                    -- Games --
                    1. Show all
                    2. Add
                    3. Delete
                    0. Back
                    """);
            int choice = consoleReader.readInt();
            switch (choice) {
                case 1 -> printGameTable();
                case 2 -> addGame();
                case 3 -> deleteGame();
                case 0 -> inSubMenu = false;
                default -> System.out.println("Invalid choice.\n");
            }
        }
    }

    public void printGameTable() {
        List<Game> games = gameService.getAllGames();
        System.out.println(AsciiTable.getTable(
                AsciiTable.FANCY_ASCII,
                games,
                Arrays.asList(
                        new Column().header("№").with(game -> String.valueOf(games.indexOf(game) + 1)),
                        new Column().header("Name").with(game -> game.getName()),
                        new Column().header("Studio").with(game -> game.getStudio()),
                        new Column().header("Release year").with(game -> String.valueOf(game.getReleaseYear())),
                        new Column().header("Create date").with(game -> String.valueOf(game.getCreatedDate()).substring(0, 10)),
                        new Column().header("Comment").with(game -> game.getComment())

                )
        ));
    }

    public void addGame() {
        System.out.print("Enter game name: ");
        String name = consoleReader.readString();

        System.out.print("Enter studio: ");
        String studio = consoleReader.readString();

        System.out.print("Enter release year: ");
        int releaseYear = consoleReader.readInt();

        System.out.print("Do you want to add a comment?(y/n): ");
        String answer = consoleReader.readString();
        String comment = null;
        if(answer.equalsIgnoreCase("y")){
            System.out.print("Enter comment about the book: ");
            comment = consoleReader.readString();
        }

        //write to object book
        Game game = new Game();
        game.setName(name);
        game.setStudio(studio);
        game.setReleaseYear(releaseYear);
        game.setComment(comment);

        gameService.addGame(game);
    }

    private void deleteGame() {
        List<Game> games = gameService.getAllGames();
        System.out.print("Enter number: ");
        int num = consoleReader.readInt();
        if(num < 1 || num > games.size()) {
            System.out.println("Invalid number. Total games: " + games.size());
            return;
        }
        Game game = games.get(num -1);
        System.out.println("Game deleted successfully.");
        gameService.deleteGame(game.getId());
    }


}
