package userInput;
import java.util.Scanner;
public class ScannerUserInput {
    public static void main (String []args) {
        int principal=3000;
        float rate=12.5f;
        int time=10;
        float simpleIntrest= principal*rate*time/100;
        System.out.println("simple intrest is "+ simpleIntrest);
    }
}
