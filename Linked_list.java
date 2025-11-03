import java.util.*;
public class Linked_list{
    public static void main (String [] args){
        List<Integer> a= new LinkedList<>();
         List<Integer> b= new ArrayList<>();
         getTimeDiff(a);
         getTimeDiff(b);


    }
    static void getTimeDiff(List<Integer> list){
        long start= System.currentTimeMillis();
        for(int i=0;i<10000;i++){
            list.add(i);

        }
        long end=System.currentTimeMillis();
        System.out.println(list.getClass().getName()+"  "+(end - start));
    }
} 