package genrics;
public class A1<T> {
    private T name;
    
    public A1(T name) {
        this.name = name;
    }

    public static void main(String[] args) {
        A1<String> a1 = new A1<>("Alice");
        a1.show("Hello");
        A1.show(123);
    }

    public <T> void show(T data) {
        System.out.println("Data: " + data);
    }
    public static <T> void show(T data) {
        System.out.println("Static Data: " + data);
    }
}