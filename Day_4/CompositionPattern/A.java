package compositionPattern;
class B{
    public void display(int x){
        System.out.println("This is the parent class");
    }
}
public class A{
    B b = new B();
    public void display(){
        b.display(0);
        System.out.println("This is the main class");
    }
    public static void main(String[] args) {
        A a = new A();
        a.display();
    }
}