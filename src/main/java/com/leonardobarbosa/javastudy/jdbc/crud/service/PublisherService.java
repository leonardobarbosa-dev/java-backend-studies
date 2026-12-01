package com.leonardobarbosa.javastudy.jdbc.crud.service;


import com.leonardobarbosa.javastudy.jdbc.crud.domain.Publisher;
import com.leonardobarbosa.javastudy.jdbc.crud.repository.PublisherRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;


public class PublisherService {

    public static void buildMenu(int operation, Scanner scanner) {

        switch (operation) {
            case 1 -> findByName(scanner);
            case 2 -> delete(scanner);
            case 3 -> save(scanner);
            case 4 -> update(scanner);
            default -> throw new IllegalArgumentException("Opção inválida!");
        }
    }

    private static void findByName(Scanner scanner) {

        System.out.println("Escreva o nome para busca ou deixe vazio para listar todos: ");
        String nameSearch = scanner.nextLine();

        List<Publisher> byName = PublisherRepository.findByName(nameSearch);

        if (byName.isEmpty()) {
            System.out.println("Publisher não encontrado");
            return;
        }

        for (Publisher publisher: byName) {
            System.out.printf("[%d] - %s%n", publisher.getId(), publisher.getName());
        }
    }

    private static void delete(Scanner scanner) {

        System.out.println("Digite o id do publisher para deletar");
        int deleteID = Integer.parseInt(scanner.nextLine());

        System.out.println("Tem certeza que deseja deletar o id: " + deleteID);
        System.out.println("y/n");
        String choice = scanner.nextLine();

        if ("y".equalsIgnoreCase(choice)) {

            boolean deleted = PublisherRepository.delete(deleteID);

            if (deleted) {
                System.out.println("Publisher deletado com sucesso");
            } else {
                System.out.println("Nenhum publisher encontrado com o ID informado");
            }

        } else {
            System.out.println("Operação cancelada");
        }
    }

    private static void save(Scanner scanner) {

        System.out.println("Digite o nome do publisher para salvar");
        String name = scanner.nextLine();

        try {
            if(PublisherRepository.existsByName(name)) {
                System.out.println("Erro: Publisher já existe");
                return;
            }

            Publisher publisher = Publisher.builder().name(name).build();
            PublisherRepository.save(publisher);

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

    private static void update(Scanner scanner) {

        System.out.println("Digite o id da publisher que deseja atualizar:");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            if (!PublisherRepository.existsById(id)) {
                System.out.println("Erro: Publisher não existe");
                return;
            }

            System.out.println("Digite o novo nome:");
            String name = scanner.nextLine();

            // Verifica se o nome está vazio ou contém apenas espaços.
            if (name.isBlank()) {
                System.out.println("Erro: O nome não pode ser vazio.");
                return;
            }

            Publisher publisher = Publisher.builder().id(id).name(name).build();
            PublisherRepository.update(publisher);

        } catch (SQLException e) {
            System.out.println("Erro ao tentar atualizar publisher" + e);
        }
    }

}