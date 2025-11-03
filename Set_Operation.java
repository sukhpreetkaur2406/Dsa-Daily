 import java.util.*;
 public class Set_Operation{
    public static void main (String [] args){
        Set<Integer> x= new HashSet<>();
        x.add(4);
        x.add(5);
        x.add(3);
        Set<Integer> y= new HashSet<>();
        y.add(1);
        y.add(9);
        y.add(4);
        y.add(5);
        x.addAll(y);
        System.out.println(x);
        x.retainAll(y);
                System.out.println(x);
       boolean a= x.containsAll(y);
                System.out.println(a);

    }
 }