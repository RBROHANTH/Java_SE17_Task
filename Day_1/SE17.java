// package record;
class SE17 {
    private String name;
    private int age;
    public String getName() {
        return name;
    }
    //Type Casting
    ///////----upCasting
    ///////----DownCasting
    public String toString(){
        return String.valueOf(age);
    }

    public SE17(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public static void main(String[] args) {
        SE17 person1 = new SE17("Rohanth", 20);
        System.out.println(person1.getName() + ", " + person1.toString());
    }
}