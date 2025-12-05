class Car {
    String brand_Name;
    String model_Name;
    int price;

    Car(String b, String m, int p){
    brand_Name = b; model_Name = m; price = p;
    }

    void show_data() {
        System.out.println(brand_Name);
        System.out.println(model_Name);
        System.out.println(price);
    }
}
class Main{
    public static void main(String[] args) {
        Car c1 = new Car("Toyota","Fortuner",50000);
        c1.show_data();
        
    }
}
