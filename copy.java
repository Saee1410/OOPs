public class copy {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.marks = new int[3];
        s1.name = "saee";
        s1.roll = 45;
        s1.password = "abcd";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;


        Student s2 = new Student(s1);
        s2.password = "xyz";
        
        for(int i = 0; i<  3; i++){
            System.out.println(s2.marks[i]);
        }
    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[]; 

 Student(){
    marks = new int[3];
 }   
 
    Student(Student s1){

        this.name = s1.name;
        this.roll = s1.roll;
       this.password = s1.password;

       marks = new int[3];
       for(int i = 0 ; i< 3 ; i++){
        this.marks[i] = s1.marks[i];
       }
    }
}