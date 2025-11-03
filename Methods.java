import java.util.Scanner;
public class Methods{
    public static void main (String [] args){
        Scanner sc= new Scanner(System.in );
        System.out.println("enter 2 number ");
        int firsrtnum=sc.nextInt();
        int secondnum= sc.nextInt();
        int result= Maxof(firsrtnum,secondnum);
                System.out.println("the max is"+ result);

       }
       static int Maxof(int a,int b){
        if (a>b){
            return a;

        }
        else{
            return b;

        
       }
    }
}