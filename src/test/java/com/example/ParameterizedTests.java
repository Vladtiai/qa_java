package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;

class ParameterizedTests {

    //Feline

    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 1",
            "5, 5"
    })
    void testFelineGetKittensWithParams(int input, int expected) {
        Feline feline = new Feline();
        assertEquals(expected, feline.getKittens(input));
    }

    //Lion

    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    void testLionDoesHaveMane(String sex, boolean expectedHasMane) throws Exception {
        Predator mockPredator = Mockito.mock(Predator.class);
        Lion lion = new Lion(sex, mockPredator);
        assertEquals(expectedHasMane, lion.doesHaveMane());
    }

    @ParameterizedTest
    @ValueSource(strings = {"самец", "самка", "лев", "львица", "САМЕЦ", "САМКА", "123", ""})
    void testLionInvalidSexThrowsException(String invalidSex) {
        Predator mockPredator = Mockito.mock(Predator.class);
        Exception exception = assertThrows(Exception.class,
                () -> new Lion(invalidSex, mockPredator));
        assertTrue(exception.getMessage().contains("Используйте допустимые значения"));
    }
}