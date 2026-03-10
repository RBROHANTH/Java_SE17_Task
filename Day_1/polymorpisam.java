class A{
    public void methodA(){
        System.out.println("This is method A");
    }   
    public void methodA(int x){
        System.out.println("This is method A with parameter: " + x);
    }
    public void methodA(String x){
        System.out.println("This is method A with parameter: " + x);
    }
}
public class B extends A{
    @Override
    public void methodA(){
        System.out.println("This is method A in class B");
    }
}
public class polymorpisam {
    public static void main(String[] args) {
        A obj = new A();
        obj.methodA(); // Calls methodA with no parameters
        obj.methodA(10); // Calls methodA with an integer parameter
        obj.methodA("Hello"); // Calls methodA with a string parameter
        B objB = new B();
        objB.methodA(); // Calls the overridden methodA in class B
    }
}