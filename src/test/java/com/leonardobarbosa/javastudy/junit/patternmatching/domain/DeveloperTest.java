package com.leonardobarbosa.javastudy.junit.patternmatching.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeveloperTest {

    @Test
    void instanceOF_ExecutesChildClassMethod_WhenObjectIsChildType() {

        Employee employeeDeveloper = new Developer(1, "Java");


        if (employeeDeveloper instanceof Developer developer) {
            assertEquals("Java", developer.getMainLanguage());
        } else {
            fail("Expected Developer instance");
        }

        // forma simplificada com JUnit
//        Developer developer = assertInstanceOf(Developer.class, employeeDeveloper);
//        assertEquals("Java", developer.getMainLanguage());

    }

}