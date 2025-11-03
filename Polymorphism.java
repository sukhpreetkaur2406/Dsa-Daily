 class Animal{
    public void walk(){
         System.out.println("animal is walking");
    }
}

 class Pet extends Animal{
     public void walk(){
        System.out.println("pet  is walking");

    }
} 
class Dog extends Pet{
    public void walk(){
        System.out.println("dog is walking");
    }
}
public class Polymorphism{
    public static void main(String [] args){
        Dog d= new Dog();
        Pet p= d;
        Animal a= d;
        d.walk();
        p.walk();

    }
}

