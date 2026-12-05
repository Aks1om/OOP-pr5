package pr6.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> array = new ArrayList<>();
        array.add("Анна"); array.add("Вера"); array.add(1, "Борис");
        System.out.println("ArrayList get: " + array.get(0));
        array.set(0, "Алина");
        System.out.println("size=" + array.size() + ", contains=" + array.contains("Борис"));
        array.remove("Борис"); array.remove(0);
        for (String name : array) System.out.println("Обход: " + name);
        System.out.println("toArray: " + Arrays.toString(array.toArray()));

        LinkedList<String> linked = new LinkedList<>();
        linked.add("Борис"); linked.addFirst("Анна"); linked.addLast("Вера");
        linked.add(1, "Глеб"); linked.set(1, "Даша");
        System.out.println("LinkedList: " + linked + ", get=" + linked.get(1) + ", size=" + linked.size() + ", contains=" + linked.contains("Даша"));
        System.out.println("Первый: " + linked.getFirst() + ", последний: " + linked.getLast());
        linked.removeFirst(); linked.removeLast(); linked.remove("Даша"); linked.remove(0);
        System.out.println("После удаления: " + Arrays.toString(linked.toArray()));
        MyArrayList<String> mine = new MyArrayList<>();
        mine.add("Анна"); mine.add("Вера"); mine.add(1, "Борис");
        System.out.println("MyArrayList: " + Arrays.toString(mine.toArray()));
    }
}
