 abstract interface Youtuber{
    abstract void video();
}
 abstract interface Student{
    abstract void study();
}
public class Person implements Youtuber,Student{
    public static void main (String[]args){
        Person obj = new Person();
        obj.video();
        obj.study();

    }
    public void video(){
        System.out.println("making video ");
    }
     public void study(){
        System.out.println("studying ");
    }

}