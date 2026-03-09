import datenstrukturklassen.linear.Queue;

/**
 * Repräsentiert ein Buch mit Titel, Autor, Ausleihstatus sowie einer Vormerk-Warteschlange von Nutzern.
 */
public class Book {
    private String title;
    private String author;
    private boolean isBorrowed;
    private Queue<User> waitlist;

    /**
     * Erzeugt ein Buch mit angegebenem Titel und Autor.
     * <ul>
     *   <li>Nach der Erzeugung ist das Buch nicht ausgeliehen.</li>
     *   <li>Die Warteschlange der Vormerkungen ist leer.</li>
     * </ul>
     *
     * @param title  der Titel des Buches; darf nicht {@code null} sein.
     * @param author der Autor des Buches; darf nicht {@code null} sein.
     */
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
        this.waitlist = new Queue<User>();
    }

    /**
     * Liefert den Titel des Buches.
     *
     * @return der Titel (nie {@code null}).
     */
    public String getTitle() { return title; }

    /**
     * Liefert den Autor des Buches.
     *
     * @return der Autor (nie {@code null}).
     */
    public String getAuthor() { return author; }

    /**
     * Liefert den Ausleihstatus.
     *
     * @return {@code true}, falls das Buch als ausgeliehen gilt; sonst {@code false}.
     */
    public boolean isBorrowed() { return isBorrowed; }

    /**
     * Kennzeichnet das Buch als ausgeliehen.
     * <ul>
     *   <li>Nach Aufruf gilt das Buch als ausgeliehen.</li>
     * </ul>
     */
    public void borrow() { this.isBorrowed = true; }

    /**
     * Kennzeichnet das Buch als verfügbar.
     * <ul>
     *   <li>Nach Aufruf gilt das Buch als nicht ausgeliehen.</li>
     * </ul>
     */
    public void returnBook() { this.isBorrowed = false; }

    /**
     * Liefert die Warteschlange der Vormerkungen.
     *
     * @return die Warteschlange (nie {@code null}).
     */
    public Queue<User> getWaitlist() { return waitlist; }

    @Override
    public String toString() {
        return title + " von " + author + (isBorrowed ? " [ausgeliehen]" : " [verfügbar]")
                + (waitlist.isEmpty() ? "" : " | Vormerkungen vorhanden");
    }
}
