public class Class_obj2 {

    class Cat {
        boolean has_furr;
        String colour, breed;
        int legs, eyes;

        public void walk() {
            System.out.println("Cat is walking");
        }

        public void eat() {
            System.out.println("Cat is eating");
        }
    }

    class Dog {
        boolean has_furr;
        String colour, breed;
        int legs, eyes;

        public void walk() {
            System.out.println("Dog is walking");
        }

        public void eat() {
            System.out.println("Dog is eating");
        }
    }

    public static void main(String[] args) {
        Class_obj2 obj = new Class_obj2();

        Cat cat1 = obj.new Cat();
        Cat cat2 = obj.new Cat();
        Dog dog1 = obj.new Dog();
        Dog dog2 = obj.new Dog();

        cat1.walk();
        cat2.eat();
        dog1.eat();
        dog2.walk();
    }
}
