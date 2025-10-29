package abstraction;
/*
interface Vehicles {
    int speed = 100;
    void display();
    void wash();
}
class Cars implements Vehicles {

    @Override
    public void display() {
        System.out.println("It's a car");
    }

    @Override
    public void wash() {
        System.out.println("Washing car");
    }
}
class Bikes implements Vehicles {

    @Override
    public void display() {
        System.out.println("It's a bike");
    }

    @Override
    public void wash() {
        System.out.println("Washing bike");
    }
}
 */
interface SecurityProtocol {
    void authenticate();
    void authorize();
    boolean isLogin();
    void logout();
}
interface SecuritySystem {
    boolean isAccountLocked();
    String generatedToken();
    void logout();
}
class MySecurityConfig implements SecurityProtocol, SecuritySystem {

    @Override
    public void authenticate() {

    }

    @Override
    public void authorize() {

    }

    @Override
    public boolean isLogin() {
        return false;
    }

    @Override
    public void logout() {

    }

    @Override
    public boolean isAccountLocked() {
        return false;
    }

    @Override
    public String generatedToken() {
        return "";
    }
}
public class InterfaceConcept {
    public static void main(String[] args) {
        /*
        Vehicle v = new Car();
        v.display();
        v.wash();
        System.out.println(Vehicles.speed);
         */
    }
}
