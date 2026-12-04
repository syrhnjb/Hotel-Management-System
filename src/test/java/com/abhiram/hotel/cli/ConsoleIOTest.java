
package com.abhiram.hotel.cli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class ConsoleIOTest {

    @Test
    void readIntAcceptsValidInput() {
        ConsoleIO console = new ConsoleIO(new Scanner("25"));

        assertEquals(25, console.readInt("Enter number: "));
    }

    @Test
    void readIntRetriesAfterInvalidInput() {
        ConsoleIO console = new ConsoleIO(new Scanner("hello\n25"));

        assertEquals(25, console.readInt("Enter number: "));
    }

    @Test
    void readDateAcceptsValidInput() {
        ConsoleIO console = new ConsoleIO(new Scanner("2026-09-16"));

        assertEquals(
                LocalDate.of(2026, 9, 16),
                console.readDate("Enter date: "));
    }

    @Test
    void readDateRetriesAfterInvalidInput() {
        ConsoleIO console = new ConsoleIO(
                new Scanner("invalid\n2026-09-16"));

        assertEquals(
                LocalDate.of(2026, 9, 16),
                console.readDate("Enter date: "));
    }

    @Test
    void readYesNoAcceptsYes() {
        ConsoleIO console = new ConsoleIO(new Scanner("yes"));

        assertTrue(console.readYesNo("Continue? "));
    }

    @Test
    void readYesNoRetriesAfterInvalidInput() {
        ConsoleIO console = new ConsoleIO(new Scanner("maybe\ny"));

        assertTrue(console.readYesNo("Continue? "));
    }

    @Test
    void readLineThrowsExceptionWhenInputIsClosed() {
        ConsoleIO console = new ConsoleIO(new Scanner(""));

        assertThrows(
                NoSuchElementException.class,
                () -> console.readLine("Enter text: "));
    }
}
