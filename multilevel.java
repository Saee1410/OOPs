public class multilevel {
    public static void main(String[] args) {
       Dog dobby = new Dog();
       dobby.eat();
       dobby.legs = 4;
       System.out.println(dobby.legs);
    }
}

class Animal {
    String color; //property

    void eat() { //function
        System.out.println("eating...");
    }

    void breath() {
        System.out.println("breathing...");
    }
    
}

class Mamal extends Animal {
    int legs;

    void walk(){
        System.out.println("walking...");
    }
}

class Dog extends Mamal {
    String breed;

    void bark(){
        System.out.println("barking..."); 
       }
}