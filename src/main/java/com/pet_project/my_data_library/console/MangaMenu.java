package com.pet_project.my_data_library.console;


import com.github.freva.asciitable.AsciiTable;
import com.github.freva.asciitable.Column;
import com.pet_project.my_data_library.persistence.entity.Manga;
import com.pet_project.my_data_library.service.MangaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class MangaMenu {

    @Autowired
    private MangaService mangaService;
    @Autowired
    private ConsoleReader consoleReader;

    public void menu(){
        boolean inSubMenu = true;
        while(inSubMenu){
            System.out.println("""
                    -- Mangas --
                    1. Show all
                    2. Add
                    3. Delete
                    0. Back
                    """);
            int choice = consoleReader.readInt();
            switch(choice){
                case 1 -> printMangaTable();
                case 2 -> addManga();
                case 3 -> deleteManga();
                case 0 -> inSubMenu = false;
                default -> System.out.println("Invalid choice.\n");
            }
        }
    }

    private void printMangaTable(){
        List<Manga> mangas = mangaService.getAllMangas();
        System.out.println(AsciiTable.getTable(
                AsciiTable.FANCY_ASCII,
                mangas,
                Arrays.asList(
                        new Column().header("№").with(manga -> String.valueOf(mangas.indexOf(manga) + 1)),
                        new Column().header("Name").with(manga -> manga.getName()),
                        new Column().header("Author").with(manga -> manga.getAuthor()),
                        new Column().header("Release year").with(manga -> String.valueOf(manga.getReleaseYear())),
                        new Column().header("Create date").with(manga -> String.valueOf(manga.getCreatedDate()).substring(0, 10)),
                        new Column().header("Comment").with(manga -> manga.getComment())
                )
        ));
    }

    private void addManga() {
        System.out.print("Enter manga name: ");
        String name = consoleReader.readString();

        System.out.print("Enter author: ");
        String author = consoleReader.readString();

        System.out.print("Enter release year: ");
        int releaseYear = consoleReader.readInt();

        System.out.print("Do you want to add a comment?(y/n): ");
        String answer = consoleReader.readString();
        String comment = null;
        if(answer.equalsIgnoreCase("y")){
            System.out.print("Enter comment about the manga: ");
            comment = consoleReader.readString();
        }

        //write to object film
        Manga manga = new Manga();
        manga.setName(name);
        manga.setAuthor(author);
        manga.setReleaseYear(releaseYear);
        manga.setComment(comment);

        mangaService.addManga(manga);
    }

    private void deleteManga() {
        List<Manga> mangas = mangaService.getAllMangas();
        System.out.print("Enter number: ");
        int num = consoleReader.readInt();
        if (num < 1 || num > mangas.size()){
            System.out.println("Invalid number. Total mangas: " + mangas.size());
        }

        Manga manga = mangas.get(num - 1);
        System.out.println("Book deleted successfully.");
        mangaService.deleteManga(manga.getId());
    }
}





