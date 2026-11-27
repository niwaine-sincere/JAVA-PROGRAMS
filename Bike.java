/**
 * Ride
 */
 interface Ride {
    void start();
} 

class Car implements Ride{
public void start(){
    System.out.println("car starts with a key");
}
}


class Mortocycle implements Ride{
    public void start(){
        System.out.println("a motorcycle uses a button to start");
    }
}

public class Bike{
    public static void main(String[] args) {
        Car c = new Car();
        Mortocycle m = new Mortocycle();
            c.start();
            m.start();
    }
}