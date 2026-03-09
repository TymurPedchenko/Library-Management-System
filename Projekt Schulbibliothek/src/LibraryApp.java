import datenstrukturklassen.linear.List;  // Vorgabe: jede Datei beginnt mit diesem Import
import java.util.Scanner;

/**
 * Text-GUI für die Schulbibliothek (View/Controller):
 * - Nutzer registrieren / anmelden / abmelden (Nutzerliste liegt in Library)
 * - Bücher anlegen / anzeigen / suchen (Bestand liegt in Library)
 * - Ausleihe / Rückgabe über Library-Methoden
 *
 * Kernlogik (Listen/Queues) ausschließlich in Library/User/Book.
 * Hier nur Benutzerführung (Konsole) – Standard-Java für I/O ist zulässig.
 */
public class LibraryApp {

    private final Library lib = new Library();
    private User currentUser = null;

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    private void run() {
        try (Scanner sc = new Scanner(System.in)) {
            printWelcome();
            boolean running = true;
            while (running) {
                printMenu();
                String choice = prompt(sc, "> ");
                switch (choice) {
                    case "1" -> registerUserUI(sc);
                    case "2" -> loginUI(sc);
                    case "3" -> addBookUI(sc);
                    case "4" -> listBooksUI();
                    case "5" -> searchBooksUI(sc);
                    case "6" -> listUsersUI();
                    case "7" -> borrowBookUI(sc);
                    case "8" -> returnBookUI(sc);
                    case "9" -> showMyBooksUI();
                    case "10" -> logoutUI();
                    case "0" -> {
                        println("\nProgramm beendet. Auf Wiedersehen!");
                        running = false;
                    }
                    default -> println("Ungültige Eingabe.");
                }
            }
        }
    }

    // ------------------- Menüs & Navigation -------------------

    private void printWelcome() {
        println("========================================");
        println("      SCHULBIBLIOTHEK LIGHT (Text-GUI)  ");
        println("========================================");
        println("Modell (Daten): Library verwaltet Bücher und Nutzer (List/Queue).");
        println("Diese Oberfläche dient der einfachen, manuellen Erprobung.\n");
    }

    private void printMenu() {
        println("\n----------------------------------------");
        println("HAUPTMENÜ " + (currentUser == null ? "(nicht angemeldet)" : "(angemeldet als: " + currentUser.getName() + ")"));
        println("----------------------------------------");
        println("1) Nutzer registrieren");
        println("2) Anmelden");
        println("3) Buch hinzufügen");
        println("4) Bücher anzeigen");
        println("5) Bücher suchen (Titel enthält …)");
        println("6) Nutzer anzeigen");
        println("7) Buch ausleihen (erfordert Anmeldung)");
        println("8) Buch zurückgeben (erfordert Anmeldung)");
        println("9) Meine ausgeliehenen Bücher anzeigen (erfordert Anmeldung)");
        println("10) Abmelden");
        println("0) Beenden");
    }

    // ------------------- Nutzeraktionen -------------------

    private void registerUserUI(Scanner sc) {
        String name = prompt(sc, "Nutzername: ").trim();
        if (name.isEmpty()) {
            println("Kein Name angegeben.");
            return;
        }
        User u = lib.registerUser(name);
        if (u == null) {
            println("Registrierung nicht erfolgt (leerer Name oder anderer Grund).");
        } else if (!u.getName().equals(name)) {
            println("Nutzer existiert bereits: " + u.getName());
        } else {
            println("Nutzer '" + name + "' registriert.");
        }
    }

    private void loginUI(Scanner sc) {
        if (currentUser != null) {
            println("Bereits angemeldet als '" + currentUser.getName() + "'. Bitte zuerst abmelden (Option 10).");
            return;
        }
        if (lib.getUsers().isEmpty()) {
            println("Noch keine Nutzer registriert. Bitte zuerst registrieren (Option 1).");
            return;
        }
        String name = prompt(sc, "Anmelden als (Name): ").trim();
        User u = lib.findUser(name);
        if (u == null) {
            println("Unbekannter Nutzer.");
            return;
        }
        currentUser = u;
        println("Angemeldet als '" + currentUser.getName() + "'.");
    }

    private void logoutUI() {
        if (currentUser == null) {
            println("Niemand angemeldet.");
            return;
        }
        println("Abgemeldet: " + currentUser.getName());
        currentUser = null;
    }

    private void listUsersUI() {
        List<User> users = lib.getUsers();
        if (users.isEmpty()) {
            println("(Keine Nutzer registriert)");
            return;
        }
        println("\nNUTZER:");
        users.toFirst();
        int i = 1;
        while (users.hasAccess()) {
            User u = users.getContent();
            println(" " + (i++) + ") " + u.getName() + " (ausgeliehen: " + u.countBorrowed() + ")");
            users.next();
        }
    }

    // ------------------- Bücher / Bestand -------------------

    private void addBookUI(Scanner sc) {
        String title = prompt(sc, "Buchtitel: ").trim();
        String author = prompt(sc, "Autor: ").trim();
        if (title.isEmpty() || author.isEmpty()) {
            println("Titel/Autor darf nicht leer sein.");
            return;
        }
        Book b = new Book(title, author);
        lib.addBook(b);
        println("Buch hinzugefügt: " + title + " von " + author);
    }

    private void listBooksUI() {
        List<Book> books = lib.getBooks();
        if (books.isEmpty()) {
            println("(Kein Bestand)");
            return;
        }
        println("\nBESTAND:");
        books.toFirst();
        int i = 1;
        while (books.hasAccess()) {
            Book b = books.getContent();
            String waitHint = b.getWaitlist().isEmpty() ? "" : " | Vormerkungen vorhanden";
            String status = b.isBorrowed() ? "[ausgeliehen]" : "[verfügbar]";
            println(" " + (i++) + ") " + b.getTitle() + " — " + b.getAuthor() + " " + status + waitHint);
            books.next();
        }
    }

    private void searchBooksUI(Scanner sc) {
        String query = prompt(sc, "Suchtext (Titel enthält): ").trim().toLowerCase();
        if (query.isEmpty()) {
            println("Keine Suchanfrage.");
            return;
        }
        List<Book> books = lib.getBooks();
        boolean found = false;
        books.toFirst();
        while (books.hasAccess()) {
            Book b = books.getContent();
            if (b.getTitle().toLowerCase().contains(query)) {
                String status = b.isBorrowed() ? "[ausgeliehen]" : "[verfügbar]";
                println(" - " + b.getTitle() + " — " + b.getAuthor() + " " + status);
                found = true;
            }
            books.next();
        }
        if (!found) println("Keine Titel gefunden, die '" + query + "' enthalten.");
    }

    // ------------------- Ausleihe / Rückgabe -------------------

    private void borrowBookUI(Scanner sc) {
        if (!ensureLoggedIn()) return;
        String title = prompt(sc, "Titel zum Ausleihen: ").trim();
        lib.borrowBook(currentUser, title);
        Book b = findByTitleLocal(title);
        if (b == null) {
            println("Titel nicht im Bestand.");
            return;
        }
        if (currentUser.hasBorrowed(b)) {
            println("Ausleihe erfolgreich: '" + b.getTitle() + "' ist nun bei " + currentUser.getName() + ".");
        } else if (!b.getWaitlist().isEmpty()) {
            println("Buch war ausgeliehen. " + currentUser.getName() + " wurde in die Vormerk-Queue eingetragen.");
        } else {
            println("Keine Änderung (prüfe Titel oder Zustand).");
        }
    }

    private void returnBookUI(Scanner sc) {
        if (!ensureLoggedIn()) return;
        String title = prompt(sc, "Titel zur Rückgabe: ").trim();
        Book b = findByTitleLocal(title);
        boolean hadBefore = (b != null) && currentUser.hasBorrowed(b);

        lib.returnBook(currentUser, title);

        if (b == null) {
            println("Titel nicht im Bestand.");
            return;
        }
        if (!hadBefore) {
            println("Keine Rückgabe durchgeführt (Buch war nicht bei dir).");
            return;
        }
        if (b.isBorrowed()) {
            println("Rückgabe erfolgt und automatisch weitergegeben (FIFO der Vormerk-Queue).");
        } else {
            println("Rückgabe erfolgt. Buch ist jetzt verfügbar.");
        }
    }

    private void showMyBooksUI() {
        if (!ensureLoggedIn()) return;
        List<Book> mine = currentUser.getBorrowedBooks();
        if (mine.isEmpty()) {
            println("Keine ausgeliehenen Bücher.");
            return;
        }
        println("Ausgeliehen von " + currentUser.getName() + ":");
        mine.toFirst();
        int i = 1;
        while (mine.hasAccess()) {
            Book b = mine.getContent();
            println(" " + (i++) + ") " + b.getTitle() + " — " + b.getAuthor());
            mine.next();
        }
    }

    // ------------------- Hilfen -------------------

    private boolean ensureLoggedIn() {
        if (currentUser == null) {
            println("Bitte zuerst anmelden (Option 2).");
            return false;
        }
        return true;
    }

    /** Lokale Hilfssuche für Anzeigezwecke (nutzt getBooks()). */
    private Book findByTitleLocal(String title) {
        if (title == null) return null;
        List<Book> books = lib.getBooks();
        books.toFirst();
        while (books.hasAccess()) {
            Book b = books.getContent();
            if (b.getTitle().equalsIgnoreCase(title)) return b;
            books.next();
        }
        return null;
    }

    private String prompt(Scanner sc, String label) {
        System.out.print(label);
        return sc.nextLine();
    }

    private void println(String s) {
        System.out.println(s);
    }
}
