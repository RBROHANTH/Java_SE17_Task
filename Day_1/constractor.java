public class Student{
    String name;
    int age;

    //constructor
    public Student(){
        name = "Unknown";
        age = 0;
    }
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    Student(){
        this("Unknown", 0);
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Student student1 = new Student("Alice", 20);
        student1.display();
        Student student2 = new Student();
        student2.display();
    }
}