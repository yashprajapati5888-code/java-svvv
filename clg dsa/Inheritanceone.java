

class Car{
    String color;
    String model;
    String brand;
    int mileage;
    int no_of_gears;

    Car(String color, String model, String brand, int milaege, int no_of_gears){
        this.color = color;
        this.model = model;
        this.brand = brand;
        this.mileage = milaege;
        this.no_of_gears = no_of_gears;

    
    }

    void applybrake(){
        System.out.print("Braking");
    }
    void applyspeed(){
        System.out.print("speed");
    }
void shiftgear(){
        System.out.print("speed");
    }
}
class Verna extends Car{
    int capacity;
    
    Verna(String color, String model, String brand, int milaege, int no_of_gears, int capacity){
    super(color,model,brand,milaege,no_of_gears);
    this.capacity = capacity;
}
    void airbags(){
        System.out.println("Airbags");
    }
    
}
public class Inheritanceone {
    public static void main(String[] args) {
        Verna v = new Verna("red", "top", "hyundai", 25, 6, 5); 
        System.out.println(v.model);
        System.out.println(v.color);
        System.out.println(v.mileage);
        System.out.println(v.no_of_gears);
        System.out.println(v.capacity);

    }
    
}
