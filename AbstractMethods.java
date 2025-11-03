 abstract class Car{
    public abstract void accelerate();
    public abstract void Carbreak();
}
class Audi extends Car {
    public void accelerate(){
        System.out.println("audi has speed ");
    }
        public void Carbreak(){
             System.out.println("audi has break");
        
    }
}
class Waganor extends Car{
    public void accelerate(){
        System.out.println("waganor has speed ");
    }
        public void Carbreak(){
             System.out.println("waganor has break ");
        
    }
}

class RepairShop{
    public static void Repaircar(Car car ){
        System.out.println("car is repaired ");

    }


}
public class AbstractMethods{
public static void main( String [] args){
    Waganor waganor= new Waganor();
    Audi audi = new Audi();
    RepairShop.Repaircar(waganor);
    RepairShop.Repaircar(audi);
}
}