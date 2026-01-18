public class Abstract {
    public static void main(String[] args) {

           Mustang myHorse = new Mustang();
           //Animal -> horse -> mustabg

        // Horse h = new Horse();
        // h.eat();
        // h.walk();
        // System.out.println(h.color);
        // h.changeColor();
        // System.out.println(h.color);

        // Chicken c = new Chicken();
        // c.eat();
        // c.walk();
    }
}

abstract class Animal {
    String color;
    Animal() {
        System.out.println("animal is created");
        color = "brown";
    }
   void eat() {
    System.out.println("animal eats");
   }
   abstract void walk();
}

class Horse extends Animal {
    Horse() {
        System.out.println("horse is created");
    }
    void changeColor() {
        color = "dark brown";
    }
    void walk() {
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang() {
        System.out.println("mustang is created");
    }
}

class Chicken extends Animal{
    void walk() {
        System.out.println("walks on 2 legs");
    }
}