abstract class Animal {
    abstract void sound();
    void eat(){
        System.out.println("animal is eating");
    }
}

class Cat extends Animal{
    @Override 
    void sound(){
System.out.println("cat mooose");
    }
}
 class Dog extends Animal{
@Override 
    void sound(){
        System.out.println("dog barks");
    }
 }
 public class Domestic{
    public static void main(String[] args) {
      Dog d =new Dog();
      d.sound();
      d.eat();
      Cat c = new Cat();
      c.sound();
      c.eat();  
    }
 }
