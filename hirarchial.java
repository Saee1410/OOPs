public class hirarchial {
    public static void main(String[] args) {
        Mamal dog = new Mamal();
        dog.eat();
        Fish shark = new Fish();
        shark.swim();
    }
}

class Animal {
    String color;

    void eat() {
        System.out.println("eating...");
    }
    void breath() {
        System.out.println("breathing...");
    }
}

class Mamal extends Animal {
    void walk() {
        System.out.println("walks");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("swims");
    }
}

class Birds extends Animal {
    void fly() {
        System.out.println("flies");
    }
}