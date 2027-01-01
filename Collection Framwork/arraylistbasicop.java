import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListOperations {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Add: " + list);

        list.add(1, 15);
        System.out.println("Add at index: " + list);

        list.addAll(List.of(40, 20));
        System.out.println("Add all: " + list);

        System.out.println("Get: " + list.get(0));

        list.set(0, 5);
        System.out.println("Set: " + list);

        list.remove(1);
        System.out.println("Remove by index: " + list);

        list.remove(Integer.valueOf(30));
        System.out.println("Remove by value: " + list);

        System.out.println("Size: " + list.size());
        System.out.println("Contains 20: " + list.contains(20));
        System.out.println("Index of 20: " + list.indexOf(20));
        System.out.println("Last index of 20: " + list.lastIndexOf(20));
        System.out.println("Sub list: " + list.subList(1, 3));

        Collections.sort(list);
        System.out.println("Sort: " + list);

        Collections.reverse(list);
        System.out.println("Reverse: " + list);

        System.out.println("Max: " + Collections.max(list));
        System.out.println("Min: " + Collections.min(list));

        System.out.print("For loop: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        System.out.print("For each: ");
        for (int number : list) {
            System.out.print(number + " ");
        }
        System.out.println();

        list.clear();
        System.out.println("Clear: " + list);
        System.out.println("Is empty: " + list.isEmpty());
    }
}