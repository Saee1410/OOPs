public class Inheritance {
    public static void main(String[] args) {
        Fish shark = new Fish(); //object of derived class
        shark.eat(); //inherifed function
    }
}

//base class
 
class Animal {
     String color; //property

    void eat() { //function
        System.out.println("eating...");
    }

    void breath() {
        System.out.println("breathing...");
    }
}

//derived class
class Fish extends Animal {
    int fins;

    void swim(){
        System.out.println("swimming...");
    }
}