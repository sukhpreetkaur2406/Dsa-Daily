public class Testln {
   
    public static <T> void printArray(T[] input) {
        for (T t : input) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {
        Integer[] A = {1, 2, 3, 4, 5};
        printArray(A); 
    }
}
