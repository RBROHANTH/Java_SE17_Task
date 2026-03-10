public class Problem1 {
    public int arr[];
    public int k;
    public Problem1() {
        arr = new int[5];
        k = 2;
    }
    public void display() {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    public void Array_Rotation_by_K_without_extra_space(){
        
    }
    public static void main(String[] args) {
        Problem1 p1 = new Problem1();
        p1.arr = new int[]{1, 2, 3, 4, 5};
        p1.display();
    }

}