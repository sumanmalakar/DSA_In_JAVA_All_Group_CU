class Student{
    String Name;
    int RollNumber;
    int age;
    Student(String Name, int RollNumber){
        this.Name = Name;
        this.RollNumber = RollNumber;
    }
    Student(String Name, int RollNumber,int age){
        this.Name = Name;
        this.RollNumber = RollNumber;
        this.age = age;
    }
    void show_data(){
        System.out.println("Student Name = "+this.Name);
        System.out.println("Student RollNum = "+this.RollNumber); 
        if(this.age != 0){
            System.out.println("Age = "+this.age);
        }
    }
}
public class Index {
    public static void main(String[] args) {
        Student s1 = new Student("Ram", 241099101);
        Student s2 = new Student("Laxman", 1010,25);
        s1.show_data();
        s2.show_data();
    }
}
