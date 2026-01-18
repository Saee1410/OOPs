public class constructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("saee");
        Student s3 = new Student(123);
        Student s4 = new Student("saee", 8)
        // System.out.println(s1.name);
    }
}

class Student {
    String name;
    int roll;

    Student(){
        System.out.println("non parameterise constructor is called");
    }

    Student(String name){
        this.name = name;
    }

    Student(int roll){
        this.roll = roll;
    }

    Student(String name, int roll){
        this.name = name;
        this.roll = roll;
    }
}