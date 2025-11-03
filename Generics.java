import java.util.*;
 class Pair<X,Y>{
    X x;
    Y y;
    public Pair(X x, Y y){
        this.x=x;
        this.y=y;

    }
    public void Tell(){
        System.out.println(x+ "and"+ y);
    }
}
public class Generics{
    public static void main(String[] args){
    Pair<String, String> P1=new Pair("ANUJ","SOOOOM");
        Pair<String, Boolean> P2=new Pair("ANUJ", false);
        P1.Tell();
        P2.Tell();

}}