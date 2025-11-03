import java.util.Scanner;
public class Whileloop{
    public static void main (String []args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int temp= n;
        int sum =0;
        while(temp>0){  // here 1st we are doing modof the lastdigit and then dividing it by 10 
        //then the last digit become 0 then we will do this step util the first elemt become 0 
        //and then we will add the mod of all in sum 
            int lastdigit= temp % 10;
            temp/=10;
            sum+= lastdigit;
                System.out.println(lastdigit +" " +temp + " " +sum);

        }
                System.out.println(" the sum of all num   " +n + " is " +sum);

    }
}