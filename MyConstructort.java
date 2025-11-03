 class Vechile{
         int wheels;
         int headlight;
         String colour;

        Vechile (int wheels){
           
            this.wheels= wheels;
            headlight=2;
        }
        Vechile(int wheels,String colour){
        this.wheels= wheels;
        this.colour=colour;
            headlight=2;
    }
    }
    public class MyConstructort{
    MyConstructort(){
        System.out.println("car is their");
    }

    public static void main(String[] args){
        Vechile car1= new Vechile(4);
        Vechile scooty = new Vechile(2,"red");
        System.out.println("car has "+ scooty.wheels + " wheels & "  + scooty.colour+ " colour");
    }
}