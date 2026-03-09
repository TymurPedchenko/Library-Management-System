import datenstrukturklassen.linear.List;

/**
 * Repräsentiert einen Nutzer mit Namen und einer Liste der aktuell ausgeliehenen Bücher.
 */
public class User {
    private String name;
    private List<Book> borrowedBooks;

    /**
     * Erzeugt einen Nutzer mit angegebenem Namen.
     * <ul>
     *   <li>Nach der Erzeugung ist die Ausleihliste leer.</li>
     * </ul>
     *
     * @param name der Name des Nutzers; darf nicht {@code null} sein.
     */
    public User(String name) {
        //hier speichere ich einfach den Namen, den ich übergeben bekomme
        this.name = name;
        //und lege eine neue leere Liste für ausgeliehene Bücher an
        borrowedBooks = new List<>();
    }

    /**
     * Liefert den Namen des Nutzers.
     *
     * @return der Name (nie {@code null}).
     */
    public String getName() { return name; }

    /**
     * Liefert die Liste der aktuell ausgeliehenen Bücher.
     *
     * @return die Liste (nie {@code null}).
     */
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    /**
     * Vermerkt ein Buch als vom Nutzer ausgeliehen.
     * <ul>
     *   <li>Ist {@code book} {@code null}, bleibt die Ausleihliste unverändert.</li>
     *   <li>Andernfalls enthält die Ausleihliste danach einen zusätzlichen Eintrag am Ende.</li>
     * </ul>
     *
     * @param book das auszuleihende Buch; darf {@code null} sein.
     */
    public void borrowBook(Book book) {
        //ich füge das Buch nur hinzu, wenn es wirklich existiert (nicht null)
        if(book != null){
            //mit append hänge ich das Buch hinten an die Liste borrowedBooks
            borrowedBooks.append(book);
        }
    }

    /**
     * Prüft, ob ein konkretes Buchobjekt in der Ausleihliste enthalten ist.
     * <ul>
     *   <li>Es wird auf Identität des Buchobjekts geprüft.</li>
     *   <li>Ist {@code book} {@code null}, wird {@code false} geliefert.</li>
     * </ul>
     *
     * @param book das zu prüfende Buch; darf {@code null} sein.
     * @return {@code true}, falls die Ausleihliste das angegebene Objekt enthält; sonst {@code false}.
     */
    public boolean hasBorrowed(Book book) {
        //wenn das übergebene Buch null ist, kann es nicht ausgeliehen sein
        if(book != null){
            //ich gehe die ganze Liste durch, weil unsere List keine contains-Methode hat
            for (borrowedBooks.toFirst(); borrowedBooks.hasAccess(); borrowedBooks.next()) {
                //hier vergleiche ich die Titel, um zu sehen, ob es das gleiche Buch ist
                if (borrowedBooks.getContent().getTitle().equalsIgnoreCase(book.getTitle())) {
                    //sobald ich ein passendes Buch finde, gebe ich true zurück
                    return true;
                }
            }
        }
        //wenn ich kein passendes Buch gefunden habe, hat der User es nicht ausgeliehen
        return false;
    }

    /**
     * Entfernt ein konkretes Buchobjekt aus der Ausleihliste, sofern vorhanden.
     * <ul>
     *   <li>Ist {@code book} {@code null} oder nicht in der Ausleihliste enthalten, bleibt die Ausleihliste unverändert.</li>
     *   <li>Andernfalls ist das angegebene Objekt danach nicht mehr in der Ausleihliste enthalten.</li>
     * </ul>
     *
     * @param book das zu entfernende Buch; darf {@code null} sein.
     */
    public void returnBook(Book book) {
        //nur wenn ein echtes Buch übergeben wird, versuche ich es zu entfernen
        if(book != null){
            //ich laufe wieder durch die Liste der ausgeliehenen Bücher
            for(borrowedBooks.toFirst(); borrowedBooks.hasAccess(); borrowedBooks.next()){
                //wenn der Titel übereinstimmt, habe ich das richtige Buch gefunden
                if(borrowedBooks.getContent().getTitle().equalsIgnoreCase(book.getTitle())){
                    //remove löscht das aktuelle Element aus der List
                    borrowedBooks.remove();
                }
            }
        }
    }

    /**
     * Liefert die Anzahl der aktuell ausgeliehenen Bücher.
     *
     * @return die Anzahl der Einträge in der Ausleihliste.
     */
    public int countBorrowed() {
        int n = 0;

        //wenn die Liste nicht leer ist, zähle ich einfach alle Elemente durch
        if(!borrowedBooks.isEmpty()){
            for(borrowedBooks.toFirst(); borrowedBooks.hasAccess(); borrowedBooks.next()){
                n++; //jedes gefundene Element erhöht den Zähler um 1
            }
        }

        //am Ende gebe ich die Anzahl der ausgeliehenen Bücher zurück
        return n;
    }

    @Override
    public String toString() {
        return name + " (ausgeliehene Bücher: " + countBorrowed() + ")";
    }




    public boolean searchList(List<String> l, String s){
        if(l.hasAccess() && s != null){
            for(l.toFirst(); l.hasAccess(); l.next()){
                if(l.getContent().equals(s)) return true;
            }
        }
        return false;
    }

    public boolean searchArray(String[] l, String s){
        if(l.length != 0 && s != null){
            for(String str : l){
                if(str.equals(s)) return true;
            }
        }

        return false;
    }


    public List<Integer> insertionSort(List<Integer> l){
        List<Integer> tmp = new List<>();

        if(l.hasAccess()){

            for(l.toFirst(); l.hasAccess(); l.next()){
                int o = l.getContent();

                for(tmp.toFirst(); tmp.hasAccess(); tmp.next()){
                    if(tmp.getContent() > o){
                        tmp.insert(o);
                        break;
                    }
                }

                if(!tmp.hasAccess()) tmp.append(o);
            }
        }

        return tmp;
    }

    public int extractMin(List<Integer> l){
        if (l.isEmpty()) {
            throw new IllegalArgumentException("Die Liste darf nicht leer sein");
        }

        l.toFirst();
        int min = l.getContent();

        for(l.toFirst(); l.hasAccess(); l.next()){
            if(l.getContent() < min){
                min = l.getContent();
            }
        }

        for(l.toFirst(); l.hasAccess(); l.next()){
            if(l.getContent() == min){
                l.remove();
                break;
            }
        }

        return min;
    }

    public List<Integer> selectionSort(List<Integer> l){
        List<Integer> sorted = new List<>();

        while(!l.isEmpty()){
            int i = extractMin(l);
            sorted.append(i);
        }

        return sorted;
    }

    public List<Integer> sort(List<Integer> l){
        if(l.isEmpty()){
            return new List<>();
        }

        l.toFirst();
        int tmp = l.getContent();
        l.remove();
        List<Integer> sorted = sort(l);

        for(sorted.toFirst(); sorted.hasAccess(); sorted.next()){
            if(sorted.getContent() > tmp){
                sorted.insert(tmp);
                break;
            }
        }

        if(!sorted.hasAccess()) sorted.append(tmp);

        return sorted;
    }

    //public int sumUp(List<Integer> l){}

    static void insertInto(int[] a, int i){
        if(a.length != 0){
            int tmp = 0;
            for(int index = i - 1; index < a.length - 1 && a[index] > a[index + 1]; index++){
                tmp = a[index];
                a[index] = a[index + 1];
                a[index + 1] = tmp;
            }


        }
    }

    static void insertIntoRect(int[] a, int i){
        if(i < a.length) {
            if (a[i - 1] > a[i]) {
                int tmp = a[i];
                a[i] = a[i - 1];
                a[i - 1] = tmp;
                insertIntoRect(a, i + 1);
            }
        }
    }
}



