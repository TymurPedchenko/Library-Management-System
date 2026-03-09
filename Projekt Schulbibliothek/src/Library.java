import datenstrukturklassen.linear.List;

import javax.print.DocFlavor;

/**
 * Zentrale Verwaltungslogik der vereinfachten Schulbibliothek
 * <ul>
 *   <li>Bücherbestand: {@code List<Book>}.</li>
 *   <li>Pro Buch: Vormerk-Warteschlange {@code Queue<User>}.</li>
 *   <li>Nutzerverwaltung: {@code List<User>}.</li>
 * </ul>
 */
public class Library {

    private List<Book> books;
    private List<User> users;

    /**
     * Erzeugt eine leere Bibliothek.
     * <ul>
     *   <li>Nach der Erzeugung sind Bücherbestand und Nutzerliste leer.</li>
     * </ul>
     */
    public Library() {
        //hier lege ich einfach zwei leere Listen an, eine für Bücher und eine für Nutzer
        books = new List<>();
        users = new List<>();
    }

    // -------------------------------------------------------------------------
    // Bestandsverwaltung (Bücher)
    // -------------------------------------------------------------------------

    /**
     * Fügt ein Buch dem Bestand hinzu.
     * <ul>
     *   <li>Ist {@code book} {@code null}, bleibt der Bestand unverändert.</li>
     *   <li>Andernfalls enthält der Bestand danach einen zusätzlichen Eintrag am Ende.</li>
     * </ul>
     *
     * @param book das hinzuzufügende Buch; darf {@code null} sein.
     */
    public void addBook(Book book) {
        //nur wenn das Buch wirklich existiert, hänge ich es an die Liste dran
        if(book != null){
            //append fügt am Ende der List ein neues Element ein
            books.append(book);
        }
    }

    /**
     * Sucht im Bücherbestand nach einem Buch mit dem angegebenen Titel (Groß-/Kleinschreibung wird nicht beachtet).
     * <ul>
     *   <li>Wird ein Buch mit passendem Titel gefunden, wird dieses Buch geliefert.</li>
     *   <li>Andernfalls wird {@code null} geliefert.</li>
     * </ul>
     *
     * @param title der gesuchte Titel; darf {@code null} sein.
     * @return das gefundene Buch oder {@code null}.
     */
    private Book findBook(String title) {
        //ich suche nur, wenn es überhaupt Bücher gibt und der Titel nicht null ist
        if(!books.isEmpty() && title != null){
            //klassische Schleife über die selbst geschriebene List-Klasse
            for(books.toFirst(); books.hasAccess(); books.next()){
                //Titel wird ohne Groß/Klein verglichen, damit es nicht so streng ist
                if(books.getContent().getTitle().equalsIgnoreCase(title)){
                    //sobald ich das erste passende Buch finde, gebe ich es zurück
                    return books.getContent();
                }
            }
        }
        //nichts gefunden oder ungültiger Titel -> null zurück
        return null;
    }

    /**
     * Liefert die Bestandsliste.
     *
     * @return die Liste der Bücher (nie {@code null}).
     */
    public List<Book> getBooks() { return books; }

    // -------------------------------------------------------------------------
    // Nutzerverwaltung
    // -------------------------------------------------------------------------

    /**
     * Registriert einen Nutzer mit Namen.
     * <ul>
     *   <li>Ist {@code name} {@code null} oder besteht nur aus Leerzeichen, wird {@code null} geliefert; die Nutzerliste bleibt unverändert.</li>
     *   <li>Existiert bereits ein Nutzer mit gleichem Namen (Groß-/Kleinschreibung wird nicht beachtet),
     *       wird dieser Nutzer geliefert; die Nutzerliste bleibt unverändert.</li>
     *   <li>Andernfalls wird ein neuer Nutzer mit diesem Namen angelegt, am Ende der Nutzerliste eingefügt und geliefert.</li>
     * </ul>
     *
     * @param name der Name des Nutzers; darf {@code null} sein.
     * @return der existierende oder neu angelegte Nutzer; oder {@code null}, falls keine Registrierung erfolgt.
     */
    public User registerUser(String name) {
        //ich überprüfe nur nicht-leere Namen; null-behandlung könnte man noch ergänzen
        if(!name.isEmpty()){
            //zuerst schaue ich, ob es den Nutzer schon gibt
            for(users.toFirst(); users.hasAccess(); users.next()){
                if(users.getContent().getName().equalsIgnoreCase(name)){
                    //wenn schon vorhanden, einfach den existierenden Nutzer zurückgeben
                    return users.getContent();
                }
            }
            //kein Nutzer mit diesem Namen vorhanden -> neuen Nutzer erzeugen
            users.append(new User(name));
            //toLast, um auf den gerade eingefügten Nutzer zu zeigen
            users.toLast();
            return users.getContent();
        }
        //bei leerem Namen wird keine Registrierung gemacht
        return null;
    }

    /**
     * Sucht in der Nutzerliste nach einem Nutzer mit angegebenem Namen (Groß-/Kleinschreibung wird nicht beachtet).
     * <ul>
     *   <li>Wird ein Nutzer mit passendem Namen gefunden, wird dieser Nutzer geliefert.</li>
     *   <li>Andernfalls wird {@code null} geliefert.</li>
     * </ul>
     *
     * @param name der gesuchte Nutzername; darf {@code null} sein.
     * @return der gefundene Nutzer oder {@code null}.
     */
    public User findUser(String name) {
        //wenn der Name leer ist, macht Suche keinen Sinn
        if(!name.isEmpty()) {
            //ich laufe durch die gesamte Nutzerliste
            for (users.toFirst(); users.hasAccess(); users.next()) {
                //wieder case-insensitive Vergleich vom Namen
                if (users.getContent().getName().equalsIgnoreCase(name)) {
                    //beim ersten Treffer gebe ich den User zurück
                    return users.getContent();
                }
            }
        }
        //nichts gefunden, also null
        return null;
    }

    /**
     * Liefert die Nutzerliste.
     *
     * @return die Liste der Nutzer (nie {@code null}).
     */
    public List<User> getUsers() { return users; }

    // -------------------------------------------------------------------------
    // Ausleihe / Rückgabe
    // -------------------------------------------------------------------------

    /**
     * Verarbeitet eine Ausleihanfrage für ein Buch mit angegebenem Titel.
     * <ul>
     *   <li>Existiert kein Buch mit passendem Titel, bleibt der Systemzustand unverändert.</li>
     *   <li>Ist das Buch verfügbar, gilt es danach als ausgeliehen und ist in der Ausleihliste des Nutzers vermerkt.</li>
     *   <li>Ist das Buch bereits ausgeliehen, enthält die Warteschlange des Buches danach den Nutzer am Ende.</li>
     * </ul>
     *
     * @param user  der ausleihende Nutzer; darf {@code null} sein.
     * @param title der Buchtitel; darf {@code null} sein.
     */
    public void borrowBook(User user, String title) {
        //ich akzeptiere nur sinnvolle Eingaben (kein leerer Titel und User muss existieren)
        if(!title.isEmpty() && user != null) {
            //zuerst suche ich das Buch im Bestand mit meiner Hilfsmethode
            Book b = findBook(title);
            //nur wenn Buch gefunden wurde und der User es noch nicht hat, geht es weiter
            if (b != null && !user.hasBorrowed(b)) {
                //Fall 1: Buch ist noch nicht ausgeliehen, dann direkt ausleihen
                if (!b.isBorrowed()) {
                    b.borrow();         //Buch-Status auf "ausgeliehen" setzen
                    user.borrowBook(b); //beim Nutzer in die Liste eintragen
                } else {
                    //Fall 2: Buch ist schon ausgeliehen, dann User wird hinten in die Warteschlange gestellt
                    b.getWaitlist().enqueue(user);
                }
            }
        }
    }

    /**
     * Verarbeitet die Rückgabe eines Buches durch einen Nutzer.
     * <ul>
     *   <li>Existiert kein Buch mit passendem Titel, bleibt der Systemzustand unverändert.</li>
     *   <li>Hat der Nutzer das Buch nicht ausgeliehen, bleibt der Systemzustand unverändert.</li>
     *   <li>Hat der Nutzer das Buch ausgeliehen, ist es danach beim Nutzer ausgetragen und
     *       <ul>
     *         <li>gilt als ausgeliehen beim ersten Nutzer der Warteschlange (falls vorhanden) und ist dort in der Ausleihliste vermerkt,</li>
     *         <li>oder gilt als verfügbar (falls keine Vormerkungen vorliegen).</li>
     *       </ul>
     *   </li>
     * </ul>
     *
     * @param user  der zurückgebende Nutzer; darf {@code null} sein.
     * @param title der Buchtitel; darf {@code null} sein.
     */
    public void returnBook(User user, String title) {
        //wieder: nur arbeiten, wenn User sinnvoll ist und Titel nicht leer
        if(!title.isEmpty() && user != null) {
            //ich suche das Buch über den Titel
            Book b = findBook(title);
            //nur wenn Buch existiert und der User es wirklich ausgeliehen hat, mache ich etwas
            if (b != null && user.hasBorrowed(b)) {
                //zuerst entferne ich das Buch aus der Ausleihliste des Nutzers
                user.returnBook(b);
                //jetzt prüfe ich, ob jemand auf dieses Buch gewartet hat
                if(!b.getWaitlist().isEmpty()){
                    //der erste in der Warteschlange bekommt das Buch automatisch
                    b.getWaitlist().front().borrowBook(b);
                    //danach entferne ich ihn aus der Queue
                    b.getWaitlist().dequeue();
                    //Buch bleibt als ausgeliehen markiert
                    b.borrow();
                } else {
                    //wenn niemand vorgemerkt ist, wird das Buch wieder frei
                    b.returnBook();
                }
            }
        }
    }
}
