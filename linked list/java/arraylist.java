1mimport java.util.ArrayList;
import java.util.Collections;

class arraylist {
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(4);
        list.add(5);
        System.out.println(list);
        int element = list.
        System.out.println(element);
        list.add(0, 1);
        System.out.println(list);
        list.remove(1);
        System.out.println(list);
        list.set(0, 7);
        System.out.println(list);
        int size = list.size();
        System.out.println(size);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        Collections.sort(list);
        System.out.println(list);

    }
}