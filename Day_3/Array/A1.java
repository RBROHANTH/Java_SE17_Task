package Array;

public class A1 {
    int[] arr;
    Object[] objArr;
    public void display() {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    public void displayObj() {
        for (Object obj : objArr) {
            System.out.print(obj + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        A1 a1 = new A1();
        a1.objArr = new Object[]{"Hello", "World", 123,23.23};
        a1.arr = new int[]{1, 2, 3, 4, 5};
        a1.display();
        a1.displayObj();
    }
}