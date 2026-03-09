import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestSuite für die Klassen Library, User und Book.
 * JUnit-Version der bisherigen manuellen Testklasse.
 */
public class TestSuite {

    /** Test A: Ausleihe eines verfügbaren Buches. */
    @Test
    void testBorrowAvailable() {
        Library lib = new Library();
        Book b = new Book("1984", "George Orwell");
        lib.addBook(b);
        User anna = new User("Anna");

        lib.borrowBook(anna, "1984");

        assertTrue(b.isBorrowed(), "Buch sollte als ausgeliehen markiert sein");
        assertTrue(anna.hasBorrowed(b), "Anna sollte das Buch besitzen");
        assertTrue(b.getWaitlist().isEmpty(), "Warteschlange sollte leer sein");
    }

    /** Test B: Ausleihe bei bereits ausgeliehenem Buch (Vormerkung). */
    @Test
    void testBorrowWithWaitlist() {
        Library lib = new Library();
        Book b = new Book("Dune", "Frank Herbert");
        lib.addBook(b);
        User a = new User("A");
        User c = new User("C");

        lib.borrowBook(a, "Dune");
        lib.borrowBook(c, "Dune"); // sollte C in die Queue setzen

        assertTrue(b.isBorrowed(), "Buch bleibt ausgeliehen");
        assertTrue(a.hasBorrowed(b), "A sollte das Buch haben");
        assertFalse(b.getWaitlist().isEmpty(), "Warteschlange sollte Einträge haben");

    }


    /** Test C: Unbekannter Titel löst keine Aktion aus. */
    @Test
    void testBorrowUnknownTitle() {
        Library lib = new Library();
        User anna = new User("Anna");

        lib.borrowBook(anna, "Nonexistent");

        assertTrue(lib.getBooks().isEmpty(), "Bibliothek bleibt unverändert");
    }
}
