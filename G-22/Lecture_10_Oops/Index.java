class Student{
    String name;
    int age;
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    Student(Student st){
        this.name = st.name;
        this.age = st.age;
    }
    void show(){
        System.out.println("Name = "+this.name);
        System.out.println("Age = "+this.age);
    }
}
public class Index {
    public static void main(String[] args) {
        Student s1 = new Student("Sam",10);
        Student s2 = new Student(s1);
        s2.show();
    }
    
}
