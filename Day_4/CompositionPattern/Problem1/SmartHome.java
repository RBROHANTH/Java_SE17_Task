class light{
    public void turnon(){
        System.out.println("Light is on");
    }
    public void turnoff(){
        System.out.println("Light is off");
    }
}
class fan{
    public void start(){
        System.out.println("Fan is on");
    }
    public void stop(){
        System.out.println("Fan is off");
    }
}
public class SmartHome {
    light l = new light();
    fan f = new fan();
    public void ActivateSmartHome(){
        l.turnon();
        f.start();
    }
    public static void main(String[] args) {
        SmartHome sh = new SmartHome();
        sh.ActivateSmartHome();
    }
}