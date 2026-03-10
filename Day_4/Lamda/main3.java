interface MyInterface {
    void myMethod();
    void anotherMethod();
    public static void main(String[] args) {
        MyInterface obj = new MyInterface() {
            @Override
            public void myMethod() {
                System.out.println("Hello from myMethod!");
            }
            @Override
            public void anotherMethod() {
                System.out.println("Hello from anotherMethod!");
            }
        };
        obj.myMethod();
        obj.anotherMethod();
    }
}