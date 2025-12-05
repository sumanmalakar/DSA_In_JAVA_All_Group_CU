class Student{
   String name;
   int RollNumber;
   int age;
   Student(String name, int age){
    this.name = name;
    this.age = age;
   }
   Student(String name, int RollNumber, int age){
    this.name = name;
    this.age = age;
    this.RollNumber = RollNumber;
   }
   void show(){
    System.out.println("Name = "+this.name);
    System.out.println("Age = "+this.age);
    if(this.RollNumber  != 0){
        System.out.println("RollNumber = "+this.RollNumber);
    }
   }
}
public class Index {
    public static void main(String[] args) {
        Student s1 = new Student("Ram", 25);
        Student s2 = new Student("ramesh", 10,241099101);
        s1.show();
        s2.show();
    }
}
