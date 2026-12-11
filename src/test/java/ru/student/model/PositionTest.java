package ru.student.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void shouldCreatePosition() {
        Position position = new Position(3, 5);

        assertEquals(3, position.getRow());
        assertEquals(5, position.getCol());
    }

    @Test
    void shouldRecognizeEqualPositions() {
        Position first = new Position(2, 4);
        Position second = new Position(2, 4);

        assertEquals(first, second);
    }

    @Test
    void shouldHaveSameHashCodeForEqualPositions() {
        Position first = new Position(2, 4);
        Position second = new Position(2, 4);

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldRecognizeDifferentPositions() {
        Position first = new Position(2, 4);
        Position second = new Position(3, 4);

        assertNotEquals(first, second);
    }
}
