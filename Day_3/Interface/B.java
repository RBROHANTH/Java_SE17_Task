package Interface;
public Interface B{
    public void print(){
            System.out.println("Hello from Interface B");
    }
}
public Interface c extends B{
    public void print(){
            System.out.println("Hello from Interface C");
    }
}
public Interface A extends B{
    public void print(){
            System.out.println("Hello from Interface A");
    }
}