package Kongu;

public interface MyInterface {
    void myMethod();
    public static void main(String[] args) {
        MyInterface obj = new MyInterface() {
            @Override
            public void myMethod() {
                System.out.println("Hello from myMethod!");
            }
        };
        obj.myMethod();
    }
}