import datenstrukturklassen.linear.List;

public class Sortieren {
    public static void main(String[] args) {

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
