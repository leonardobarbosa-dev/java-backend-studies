package com.leonardobarbosa.javastudy.jdbc.crud.test;

import com.leonardobarbosa.javastudy.jdbc.crud.service.AnimeService;
import com.leonardobarbosa.javastudy.jdbc.crud.service.PublisherService;

import java.util.Scanner;

public class CrudTest {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            int operation;
            mainMenu();

            operation = Integer.parseInt(scanner.nextLine());
            if (operation == 0) {
                System.out.println("Saindo...");
                break;
            }

            switch (operation) {
                case 1 -> publisherMenu();
                case 2 -> animeMenu();
                default -> System.out.println("Opção inválida!");

            }

        }
    }

    private static void mainMenu() {

        System.out.println("---CRUD---");
        System.out.println("1. Publisher");
        System.out.println("2. Anime");
        System.out.println("0. Sair");

        System.out.println("Escolha uma opção:");
    }

    private static void publisherMenu() {

        while (true) {

            System.out.println("---PUBLISHER---\n");
            menuOptions();


            int operation;
            operation = Integer.parseInt(scanner.nextLine());
            if (operation == 9) {
                break;
            }

            PublisherService.buildMenu(operation, scanner);

        }

    }

    private static void animeMenu() {

        while (true) {

            System.out.println("---ANIME---");
            menuOptions();


            int operation;
            operation = Integer.parseInt(scanner.nextLine());
            if (operation == 9) {
                break;
            }

            AnimeService.buildMenu(operation, scanner);

        }
    }

    private static void menuOptions() {
        System.out.println("1. Buscar nomes");
        System.out.println("2. Deletar");
        System.out.println("3. Salvar");
        System.out.println("4. Atualizar\n");
        System.out.println("9. Voltar");
        System.out.println("Escolha uma opção:");
    }
}
