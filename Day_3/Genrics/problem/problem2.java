public class problem2<T extends Comparable<T>>{
    private T V1;
    private T V2;
    private T V3;

    public problem2(T V1, T V2, T V3) {
        this.V1 = V1;
        this.V2 = V2;
        this.V3 = V3;
    }

    public static void main(String[] args) {
        problem2<String> p2 = new problem2<>("Alice", "Bob", "Charlie");
        p2.display_the_Maximum();
        p2.display();
    }

    public void display() {
        System.out.println("Values: " + V1 + ", " + V2 + ", " + V3);
    }

    public void display_the_Maximum() {
        T max = V1;
        if (V2 != null && V2.compareTo(max) > 0) {
            max = V2;
        }
        if (V3 != null && V3.compareTo(max) > 0) {
            max = V3;
        }
        System.out.println("Maximum Value: " + max);
    }
}