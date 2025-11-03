import java.util.*;

public class CreateLandAddition {
    public static void main(String[] args) {
        LinkedList<String> l2 = new LinkedList<String>();
        l2.add("Mumbai");
        l2.add("Chennai");
        l2.add("Kolkata");
        l2.add("Delhi");
        l2.add("Chandigarh");

        System.out.println("LinkedList: " + l2);

        Iterator<String> itr = l2.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
