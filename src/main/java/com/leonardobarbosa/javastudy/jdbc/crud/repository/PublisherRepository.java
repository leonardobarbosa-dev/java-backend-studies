package com.leonardobarbosa.javastudy.jdbc.crud.repository;


import com.leonardobarbosa.javastudy.jdbc.crud.connection.ConnectionFactory;
import com.leonardobarbosa.javastudy.jdbc.crud.domain.Publisher;
import lombok.extern.log4j.Log4j2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Log4j2
public class PublisherRepository {

    // Find
    public static List<Publisher> findByName(String nameSearch) {

        System.out.println("Buscando pelo nome: " + nameSearch);
        // Lista que armazenará os publishers encontrados e será retornada pelo metodo
        List<Publisher> publishers = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = createPreparedStatementFindByName(connection, nameSearch);
             ResultSet resultSet = statement.executeQuery()) {

            // next() avança para a próxima linha e retorna true enquanto houver registros
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");

                // Cria um Publisher com os dados do registro atual e adiciona à lista
                Publisher publisher = Publisher.builder().id(id).name(name).build();
                publishers.add(publisher);
            }

        } catch (SQLException e) {
            log.error("Erro ao buscar publishers", e);
        }

        // Retorna a lista com os publishers encontrados
        return publishers;
    }

    private static PreparedStatement createPreparedStatementFindByName(Connection connection, String name) throws SQLException {
        // Busca publishers cujo nome contenha o texto informado.
        String sql = """
                SELECT id, name
                FROM anime_store.publisher
                WHERE name LIKE ?;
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
            log.error("Erro ao tentar deletar publisher", e);
        }
        return false;
    }

    private static PreparedStatement createPreparedStatementDelete(Connection connection, int id) throws SQLException {
        // O id identifica o publisher que será excluído.
        String sql = """
                DELETE FROM anime_store.publisher
                WHERE id = ?;
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setInt(1, id);
        return preparedStatement;
    }

    // Save
    public static void save(Publisher publisher) {

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = createPreparedStatementSave(connection, publisher)) {

            // executeUpdate() executa o INSERT e retorna a quantidade de linhas afetadas.
            preparedStatement.executeUpdate();
            System.out.println("Publisher salvo no banco...");

        } catch (SQLException e) {
            log.error("Erro ao salvar publisher", e);
        }
    }

    private static PreparedStatement createPreparedStatementSave(Connection connection, Publisher publisher) throws SQLException {

        String sql = """
                INSERT INTO publisher
                (name)
                VALUES(?);
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1, publisher.getName());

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
            FROM publisher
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
    public static void update(Publisher publisher) {

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = createPreparedStatementUpdate(connection, publisher)) {

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Publisher atualizado com sucesso!");
            } else {
                System.out.println("Nenhum publisher atualizado");
            }

        } catch (SQLException e) {
            log.error("Erro ao tentar atualizar publisher", e);
        }
    }

    private static PreparedStatement createPreparedStatementUpdate(Connection connection, Publisher publisher) throws SQLException {
        // O id identifica o publisher que será alterado.
        String sql = """
                UPDATE anime_store.publisher
                SET name = ?
                WHERE id = ?;
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // Define o novo nome e o id do publisher nos parâmetros da consulta
        preparedStatement.setString(1, publisher.getName());
        preparedStatement.setInt(2, publisher.getId());

        return preparedStatement;
    }

    public static boolean existsById(int id) throws SQLException {

        String sql = """
            SELECT 1
            FROM anime_store.publisher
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
}
