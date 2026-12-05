package com.leonardobarbosa.javastudy.jdbc.crud.service;

import com.leonardobarbosa.javastudy.jdbc.crud.domain.Anime;
import com.leonardobarbosa.javastudy.jdbc.crud.domain.Publisher;
import com.leonardobarbosa.javastudy.jdbc.crud.repository.AnimeRepository;
import com.leonardobarbosa.javastudy.jdbc.crud.repository.PublisherRepository;
import lombok.extern.log4j.Log4j2;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

@Log4j2
public class AnimeService {

    public static void buildMenu(int operation, Scanner scanner) {

        switch (operation) {
            case 1 -> findByName(scanner);
            case 2 -> delete(scanner);
            case 3 -> save(scanner);
            case 4 -> update(scanner);
            default -> System.out.println("Opção inválida!");
        }
    }

    private static void findByName(Scanner scanner) {

        System.out.println("Escreva o nome para busca ou deixe vazio para listar todos: ");
        String nameSearch = scanner.nextLine();

        try {
            List<Anime> byName = AnimeRepository.findByName(nameSearch);


            if (byName.isEmpty()) {
                System.out.println("Anime não encontrado");
                return;
            }

            for (Anime anime : byName) {
                System.out.printf("[%d] - %s - episódios: %d - Publisher: %s%n",
                        anime.getId(),
                        anime.getName(),
                        anime.getEpisodes(),
                        anime.getPublisher().getName());
            }
        } catch (SQLException e) {
            log.error("Erro ao buscar anime", e);
        }
    }

    private static void delete(Scanner scanner) {

        System.out.println("Digite o id do anime para deletar");
        int deleteID = Integer.parseInt(scanner.nextLine());

        System.out.println("Tem certeza que deseja deletar o id: " + deleteID);
        System.out.println("y/n");
        String choice = scanner.nextLine();

        if ("y".equalsIgnoreCase(choice)) {

            boolean deleted = AnimeRepository.delete(deleteID);

            if (deleted) {
                System.out.println("Anime deletado com sucesso");
            } else {
                System.out.println("Nenhum anime encontrado com o ID informado");
            }

        } else {
            System.out.println("Operação cancelada");
        }
    }

    private static void save(Scanner scanner) {

        System.out.println("Digite o nome do anime para salvar");
        String name = scanner.nextLine();

        try {

            if (name.isBlank()) {
                System.out.println("Erro: o nome não pode ser vazio");
                return;
            }

            if (AnimeRepository.existsByName(name)) {
                System.out.println("Erro: Anime já existe");
                return;
            }

            System.out.println("Digite a quantidade de episódios:");
            Integer episodes = Integer.parseInt(scanner.nextLine());

            if (episodes <= 0) {
                System.out.println("Erro: episódios não podem ser negativos ou zero");
                return;
            }

            System.out.println("Digite o id da Publisher");
            Integer publisherId = Integer.parseInt(scanner.nextLine());

            if (!PublisherRepository.existsById(publisherId)) {
                System.out.println("Erro: publisher não existe");
                return;
            }

            Publisher publisher = Publisher.builder().id(publisherId).build();

            Anime anime = Anime.builder()
                    .name(name)
                    .episodes(episodes)
                    .publisher(publisher).build();

            AnimeRepository.save(anime);

        } catch (SQLException e) {
            log.error("Erro ao salvar anime", e);
        }
    }

    private static void update(Scanner scanner) {

        System.out.println("Digite o id da anime que deseja atualizar:");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            if (!AnimeRepository.existsById(id)) {
                System.out.println("Erro: Anime não existe");
                return;
            }

            System.out.println("Digite o novo nome:");
            String name = scanner.nextLine();

            // Verifica se o nome está vazio ou contém apenas espaços.
            if (name.isBlank()) {
                System.out.println("Erro: O nome não pode ser vazio.");
                return;
            }

            // Verifica se o nome já está atribuído a algum id
            if (AnimeRepository.existsByNameAndIdNot(name, id)){
                System.out.println("Já existe um anime cadastrado com esse nome!");
                return;
            }

            System.out.println("Digite a quantidade de episódios");
            Integer episodes = Integer.parseInt(scanner.nextLine());

            if (episodes <= 0) {
                System.out.println("Erro: episódios não podem ser negativos ou zero");
                return;
            }

            System.out.println("Digite o id da Publisher");
            Integer publisherId = Integer.parseInt(scanner.nextLine());

            if (!PublisherRepository.existsById(publisherId)) {
                System.out.println("Erro: publisher não existe");
                return;
            }

            Publisher publisher = Publisher.builder()
                    .id(publisherId)
                    .build();

            Anime anime = Anime.builder()
                    .id(id)
                    .name(name)
                    .episodes(episodes)
                    .publisher(publisher)
                    .build();
            AnimeRepository.update(anime);

        } catch (SQLException e) {
            log.error("Erro ao atualizar anime", e);
        }
    }
}
