package com.leonardobarbosa.javastudy.junit.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonRecordTest {
    private PersonRecord personRecord1;
    private PersonRecord personRecord2;
    private PersonRecord personRecord3;

    @BeforeEach
    void setUp() {
        personRecord1 = new PersonRecord("Leonardo", 27);
        personRecord2 = new PersonRecord("Leonardo", 27);
        personRecord3 = new PersonRecord("Leonardo", 30);
    }

    @Test
    void record_ShouldCreatePersonRecord_WhenValidArgumentsArePassed() {

        assertNotNull(personRecord1);
    }

    @Test
    void record_ShouldReturnComponents_WhenAccessorsAreCalled() {

        assertEquals("Leonardo", personRecord1.name());
        assertEquals(27, personRecord1.age());
    }

    @Test
    void equals_ShouldReturnTrue_WhenRecordsHaveSameComponents() {

        assertEquals(personRecord1, personRecord2);
    }

    @Test
    void equals_ShouldReturnFalse_WhenRecordsHaveDifferentComponents() {

        assertNotEquals(personRecord1, personRecord3);
    }

    @Test
    void toString_ShouldReturnRecordRepresentation_WhenCalled() {

        assertEquals("PersonRecord[name=Leonardo, age=27]", personRecord1.toString());
    }

    @Test
    void constructor_ThrowsNullPointerException_WhenNameIsNull() {
        assertThrows(NullPointerException.class, () ->
                new PersonRecord(null, 27)
        );
    }

    @Test
    void constructor_ThrowsIllegalArgumentException_WhenAgeIsLowerOrEqualsZero() {
        assertThrows(IllegalArgumentException.class, () ->
                new PersonRecord("Leonardo", 0)
        );
    }

}