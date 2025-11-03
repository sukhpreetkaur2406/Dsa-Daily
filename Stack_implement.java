import java.util.*;
public class Stack_implement{
    public static void main (String [] args){
        Stack<Integer> a= new Stack<>();
        Scanner sc= new Scanner(System.in);
        int choice;
         System.out.println("operation available");
         System.out.println("1. add element");
         System.out.println("2. remove element");
         System.out.println("3. last element that is added to stack");
         System.out.println("4. display");
         System.out.println("5: exit");
         do {
            System.out.print("    enter choice 1-5 :  ");
            choice= sc.nextInt();
            switch (choice){
                case 1:
                System.out.print("enter element to be added  :" );
                int value= sc.nextInt();
                a.push(value);
                System.out.print("pushed : " + value + " done ");
                break;
                 case 2:
                    if(!a.isEmpty()){
                        int popped =  a.pop();
                        System.out.print("element poped : " + popped + " done  ");
                    } 
                    else {
                        System.out.print("stack is empty :");
                    } break;
                    case 3:
                    if(!a.isEmpty()){
                         System.out.print("top element on stack : "+ a.peek() );
                    }
                    else{
                        System.out.print("stack is empty :");
                    }
                    break;
                    case 4:
                        if(!a.isEmpty()){
                            System.out.print("current stack :  " + a );
                        }
                        else{
                             System.out.print("stack is empty :");
                        }
                        case 5:
                        System.out.print("exit the menu :");
                        break;
                        default:
                            System.out.print("in valid choice :");

               

            }
            

         }
        while(choice!=4);
        sc.close();
 }
}