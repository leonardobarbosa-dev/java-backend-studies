package com.leonardobarbosa.javastudy.junit.service;

import com.leonardobarbosa.javastudy.junit.domain.Person;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class PersonServiceTest {

    private Person adult;
    private Person notAdult;
    private PersonService personService;

    // Anotação que marca um metodo que será executado antes de cada metodo @Test da classe
    @BeforeEach
    void setUp() {

        adult = new Person(18);
        notAdult = new Person(17);
        personService = new PersonService();
    }

    @Test
    @DisplayName("Deve retornar false para idade menor que 18")
    void isAdult_ReturnFalse_WhenAgeIsLowerThan18() {
        Assertions.assertFalse(personService.isAdult(notAdult));
    }

    @Test
    @DisplayName("Deve retornar true para idade maior ou igual a 18")
    void isAdult_ReturnTrue_WhenAgeIsGreaterOrEqualsThan18() {
        Assertions.assertTrue(personService.isAdult(adult));
    }

    @Test
    @DisplayName("Deve lançar NullPointerException se Person for null")
    void isAdult_ThrowsNullPointerException_WhenPersonIsNull() {
        Assertions.assertThrows(NullPointerException.class, () -> personService.isAdult(null));
    }

    @Test
    @DisplayName("Deve retornar uma lista apenas com adultos")
    void filterRemovingNotAdult_ReturnListWithAdultOnly_WhenListOfPersonWithAdultIsPassed() {
        Person minor = new Person(17);
        Person adult1 = new Person(19);
        Person adult2 = new Person(21);
        Person adult3 = new Person(29);

        List<Person> personList = List.of(minor, adult1, adult2, adult3);

        // Execução
        List<Person> result = personService.filterRemovingNotAdult(personList);

        // Verificação
        Assertions.assertEquals(3, result.size());
        Assertions.assertFalse(result.contains(minor));
        Assertions.assertTrue(result.containsAll(List.of(adult1, adult2, adult3)));
    }

}