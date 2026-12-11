package ru.student.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellTest {

    @Test
    void shouldCreateWall() {
        Cell cell = new Cell(true);

        assertTrue(cell.isWall());
        assertFalse(cell.isPassage());
    }

    @Test
    void shouldCreatePassage() {
        Cell cell = new Cell(false);

        assertFalse(cell.isWall());
        assertTrue(cell.isPassage());
    }

    @Test
    void shouldChangeCellState() {
        Cell cell = new Cell(true);

        cell.setWall(false);

        assertFalse(cell.isWall());
        assertTrue(cell.isPassage());
    }
}
