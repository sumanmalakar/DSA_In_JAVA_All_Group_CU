class Student{
    String Name;
    int age;
    Student(String Name, int age){
        this.Name = Name;
        this.age = age;
    }
    Student(Student st){
        this.Name = st.Name;
        this.age = st.age;
    }
    void show(){
        System.out.println("Name = "+this.Name);
        System.out.println("Age = "+this.age);
    }
}
public class App {
    public static void main(String[] args) {        
        Student s1 = new Student("Ramesh", 10);
        Student s2 = new Student(s1);
        s1.show();
        s2.show();
    }
}
