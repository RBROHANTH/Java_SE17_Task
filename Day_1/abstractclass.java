public abstract class abstractclass {
    abstract void display(); // Abstract method (no body)
    // public static void main(String[] args) {
    //     // We cannot create an instance of an abstract class
    //     // abstractclass obj = new abstractclass(); // This will cause a compilation error
    // }
}

public class parent{
    void display(){
        System.out.println("This is the parent class.");
    }
}   
public class child extends parent{
    void display(){
        System.out.println("This is the child class.");
    }
    public static void main(String[] args) {
        child c = new child();
        c.display(); // This will call the child class's display method
    }
}