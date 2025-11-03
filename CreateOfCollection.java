import java.util.*;

class Student {
    String name;
    double marks;

    Student(String s, double m) {
        name = s;
        marks = m;
    }

    void printData() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class CreateOfCollection {
    public static void main(String[] args) {
        // Create Student array and populate
        Student[] sArray = new Student[4];
        sArray[0] = new Student("Ram", 443);
        sArray[1] = new Student("Sham", 533);
        sArray[2] = new Student("Anil", 422);
        sArray[3] = new Student("Sonam", 663);

        // Convert array to LinkedList
        LinkedList<Student> l1 = new LinkedList<>(Arrays.asList(sArray));

        // Iterate through LinkedList
        Iterator<Student> itr = l1.iterator();
        while (itr.hasNext()) {
            Student temp = itr.next();
            temp.printData();
            System.out.println();
        }
    }
}

