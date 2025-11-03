import java.util.Scanner;


public class Ifelseif_class{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter marks <=30");
        int marks=sc.nextInt();
        if(marks<10){
            System.out.println("marks less than 10");
            
        } 
        else if(marks>10 && marks<=20)
        {
            System.out.println("marks are btw 10 & 20");
        }
        else if(marks>=21 && marks<=30){
            System.out.println("marks are btw 21 & 30");
        }
        else{
            System.out.println("marks is greater than 30");
        }


    }
}