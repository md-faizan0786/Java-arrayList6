import java.util.ArrayList;
import java.util.Collections;

public class arrayList6 {
    public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }
    public static void main(String args[]) {
         ArrayList<Integer> list = new ArrayList<>();
        //Add operation
        list.add(9);     //O(1)
        list.add(5);
        list.add(2);
        list.add(3);
        list.add(6);
        System.out.println(list);

        Collections.sort(list);  // ascending order
        System.out.println(list);

        // descending
        Collections.sort(list, Collections.reverseOrder());
        // comparator - fxn  logic
        System.out.println(list);
    }    
}
