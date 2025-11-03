class Fruit 
{    
String name;
String color;   
Fruit() 
{      
this.name = "Apple";      
this.color = "Red";       
System.out.println("Default Constructor: Fruit Name = " + name + ", Color = " + color);    
}    
Fruit(String name, String color) {      
this.name = name;        
this.color = color;     
System.out.println("Parameterized Constructor: Fruit Name = " + name + ", Color = " + color);
    }    
public static void main(String[] args) {       
Fruit defaultFruit = new Fruit();            
Fruit mango = new Fruit("Mango", "Yellow");       
Fruit banana = new Fruit("Banana", "Yellow");
}
}



