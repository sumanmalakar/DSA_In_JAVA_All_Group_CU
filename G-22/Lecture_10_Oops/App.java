class Student{
    String name;
    int age;
    int RollNumber;
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
     Student(String name, int age, int RollNumber){
        this.name = name;
        this.age = age;
        this.RollNumber = RollNumber;
    }
    void show(){
        System.out.println("Name = "+this.name);
        System.out.println("Age = "+this.age);
        if(this.RollNumber != 0){
            System.out.println("Roll No. = "+this.RollNumber);
        }
    }}
public class App {
    public static void main(String[] args) {
        Student s1 = new Student("Sam",10);
        Student s2 = new Student("Sam",10,241099101);
        s1.show();
        s2.show();
    }
}
