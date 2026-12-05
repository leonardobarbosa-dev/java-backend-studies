package com.leonardobarbosa.javastudy.jdbc.crud.repository;


import com.leonardobarbosa.javastudy.jdbc.crud.connection.ConnectionFactory;
import com.leonardobarbosa.javastudy.jdbc.crud.domain.Anime;
import com.leonardobarbosa.javastudy.jdbc.crud.domain.Publisher;
import lombok.extern.log4j.Log4j2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Log4j2
public class AnimeRepository {

    // Find
    public static List<Anime> findByName(String nameSearch) throws SQLException {

        System.out.println("Buscando pelo nome: " + nameSearch);
        // Lista que armazenará os animes encontrados e será retornada pelo metodo.
        List<Anime> animes = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = createPreparedStatementFindByName(connection, nameSearch);
             ResultSet resultSet = statement.executeQuery()) {

            // next() avança para a próxima linha e retorna true enquanto houver registros
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int episodes = resultSet.getInt("episodes");

                int publisherId = resultSet.getInt("publisher_id");
                String publisherName = resultSet.getString("publisher_name");

                // Cria um Publisher e um Anime
                Publisher publisher = Publisher.builder()
                        .id(publisherId)
                        .name(publisherName)
                        .build();

                Anime anime = Anime.builder()
                        .id(id)
                        .name(name)
                        .episodes(episodes)
                        .publisher(publisher)
                        .build();

                animes.add(anime);
            }

        }

        // Retorna a lista com os animes encontrados
        return animes;
    }

    private static PreparedStatement createPreparedStatementFindByName(Connection connection, String name) throws SQLException {
        // Busca animes cujo nome contenha o texto informado.
        String sql = """
                SELECT
                    a.id,
                    a.name,
                    a.episodes,
                    p.id AS publisher_id,
                    p.name AS publisher_name
                FROM anime_store.anime a
                JOIN anime_store.publisher p
                    ON a.publisher_id = p.id
                WHERE a.name LIKE ?;
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // caracteres curinga devem ser concatenados ao valor do parâmetro que será injetado
        preparedStatement.setString(1, "%" + name + "%");
        return preparedStatement;
    }

    // Delete
    public static boolean delete(int id) {

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = createPreparedStatementDelete(connection, id)) {

            // executeUpdate() executa o DELETE e retorna a quantidade de linhas afetadas.
            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            log.error("Erro ao tentar deletar anime", e);
        }
        return false;
    }

    private static PreparedStatement createPreparedStatementDelete(Connection connection, int id) throws SQLException {
        // O id identifica o anime que será excluído.
        String sql = """
                DELETE FROM anime_store.anime
                WHERE id = ?;
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setInt(1, id);
        return preparedStatement;
    }

    // Save
    public static void save(Anime anime) {

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = createPreparedStatementSave(connection, anime)) {

            // executeUpdate() executa o INSERT e retorna a quantidade de linhas afetadas.
            preparedStatement.executeUpdate();
            System.out.println("Anime salvo no banco...");

        } catch (SQLException e) {
            log.error("Erro ao salvar anime", e);
        }
    }

    private static PreparedStatement createPreparedStatementSave(Connection connection, Anime anime) throws SQLException {

        String sql = """
                INSERT INTO anime
                (name, episodes, publisher_id)
                VALUES(?, ?, ?);
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1, anime.getName());
        preparedStatement.setInt(2, anime.getEpisodes());
        preparedStatement.setInt(3, anime.getPublisher().getId());


        return preparedStatement;
    }

    public static boolean existsByName(String name) throws SQLException {

        /*
        Encontrou um registro: retorna true
        Não encontrou: retorna false
        Ocorreu um erro SQL: propaga a exceção para o Service
         */

        String sql = """
                SELECT 1
                FROM anime_store.anime
                WHERE name = ?
                LIMIT 1;
                """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, name);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    // Update
    public static void update(Anime anime) throws SQLException {

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = createPreparedStatementUpdate(connection, anime)) {

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Anime atualizado com sucesso!");
            } else {
                System.out.println("Nenhum anime atualizado");
            }

        }
    }

    private static PreparedStatement createPreparedStatementUpdate(Connection connection, Anime anime) throws SQLException {
        // O id identifica o anime que será alterado.
        String sql = """
                UPDATE anime_store.anime
                SET name = ?, episodes = ?, publisher_id = ?
                WHERE id = ?;
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // Define o novo nome e o id do anime nos parâmetros da consulta
        preparedStatement.setString(1, anime.getName());
        preparedStatement.setInt(2, anime.getEpisodes());
        preparedStatement.setInt(3, anime.getPublisher().getId());
        preparedStatement.setInt(4, anime.getId());

        return preparedStatement;
    }

    public static boolean existsById(int id) throws SQLException {

        String sql = """
                SELECT 1
                FROM anime_store.anime
                WHERE id = ?
                LIMIT 1;
                """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    public static boolean existsByNameAndIdNot(String name, int id) throws SQLException {
        String sql = """
            SELECT 1
            FROM anime_store.anime
            WHERE name = ? AND id <> ?
            LIMIT 1;
            """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
