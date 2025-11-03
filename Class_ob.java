public class Class_obj{

    class cat{
        boolean has_furr;
        String colour,bread;
        int legs,eyes;
        public void walk(){
            System.out.println("cat is walking");

        }
        public void eat(){
                        System.out.println("cat is eating");

        }


    }
    class dog{
        boolean has_furr;
        String colour,bread;
        int legs,eyes;
        public void walk(){
            System.out.println("dog is walking");

        }
        public void eat(){
                        System.out.println("doh is eating");

        }
    }


    public static void main(String[]args){
                Class_obj obj = new Class_obj();

        cat.cat1=obj.new cat();
        cat.cat2=obj.new cat();
        dog.dog1=obj.new dog();
        dog.dog2=obj.new dog();
        cat1.walk();
        cat2.eat();
        dog1.eat();
        dog2.walk();
    }
}

