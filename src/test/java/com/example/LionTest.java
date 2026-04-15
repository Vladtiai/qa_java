package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    Predator mockPredator;

    @Test
    void testGetKittens() throws Exception {
        Mockito.when(mockPredator.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", mockPredator);
        assertEquals(3, lion.getKittens());
    }

    @Test
    void testGetFood() throws Exception {
        List<String> expectedFood = List.of("Антилопа", "Зубр");
        Mockito.when(mockPredator.eatMeat()).thenReturn(expectedFood);
        Lion lion = new Lion("Самец", mockPredator);
        assertEquals(expectedFood, lion.getFood());
    }
}