class Car {
    String brandName;
    String ModelName;
    int price;

    Car(String b, String m, int p){
        brandName = b;
        ModelName = m;
        price = p;
    }

    void show_data(){
        System.out.println("BrandName = "+brandName);
        System.out.println("ModelName = "+ModelName);
        System.out.println("Price = "+price);
    }
}
public class Main{
    public static void main(String[] args) {
        Car c1 = new Car("Toyota","Fortuner",50000);
        c1.show_data();
    }
}