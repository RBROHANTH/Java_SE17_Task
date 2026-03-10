public class Campare {

    // static int campare(int a, int b, int c) {
    //     if (a >= b && a >= c) return a;
    //     else if (b >= a && b >= c) return b;
    //     else return c;
    // }
    public int compareTo(A a){
        return this.age-a.age;
    }

    public static void main(String[] args) {
        Campare c = new Campare();
        System.out.println("Greatest of " + a + ", " + b + ", " + c + " is: " + c.compareTo(12));
    }
}
