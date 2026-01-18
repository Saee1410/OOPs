public class gettersetter {
    public static void main(String[] args) { // Main method add keli
        Pen p1 = new Pen();
        
        p1.setColor("Blue");
        System.out.println(p1.getColor()); // 'getColr' la 'getColor' kara
        
        p1.setTip(5);
        System.out.println(p1.getTip()); // Hi method khali add keli aahe
        
        p1.setColor("yellow");
        System.out.println(p1.getColor());
    }
}

class Pen {
    private String color;
    private int tip;

    // Getter for color
    String getColor() {
        return this.color;
    }

    // Setter for color
    void setColor(String newColor) {
        this.color = newColor;
    }

    // Getter for tip (He missing hote)
    int getTip() {
        return this.tip;
    }

    // Setter for tip
    void setTip(int tip) {
        this.tip = tip;
    }
}


















// public class gettersetter {
//     Pen p1 = new Pen();
//     p1.setColor("Blue");
//     System.out.println(p1.getColr());
//     p1.setTip(5);
//     System.out.println(p1.getTip());
//     p1.setColor("yellow");
//     System.out.println(p1.getColor());
// }
// class Pen {
//    private String color;
//     private int tip;

//     String getColor(){
//         return this.color;
//     }
//     void setColor(String newColor){
//         color = newColor;
//     }

//     void setTip(int tip){
//        this.tip = tip;
//         }
// }