public abstract class A{
    abstract void name(); // Abstract method (no body)
    abstract void age(); // Abstract method (no body)
    abstract void Marks(); // Abstract method (no body)
}
public class student extends A{
    @Override
    void name(){
        System.out.println("Name: Alice");
    }
    @Override
    void age(){
        System.out.println("Age: 20");
    }
    @Override
    void Marks(){
        System.out.println("Marks: 85");
    }
    public static void main(String[] args) {
        student s = new student();
        s.name();
        s.age();
        s.Marks();
    }
}