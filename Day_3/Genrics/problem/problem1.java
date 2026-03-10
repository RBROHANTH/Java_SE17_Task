public class problem1<T,U>{
    private T name;
    private U age;

    public problem1(T name, U age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        problem1<String, Integer> p1 = new problem1<>("Alice", 30);
        p1.display();
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}