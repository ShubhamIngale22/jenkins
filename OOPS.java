// class Pen {
//     String color;
//     String type;

//     public void write(){
//         System.out.println("Write something");
//     }

//     public void info (){
//         System.out.println(this.color);
//         System.out.println(this.type);
//     }

// }

// public class OOPS {
//     public static void main(String[] args) {
//         Pen p1=new Pen();
//         Pen p2=new Pen();

//         p1.color="red";
//         p1.type="Ball-pen";
//         p2.color="Blue";
//         p2.type="Ink-pen";

//         p1.write();
//         p1.info();
//         p2.info();
//     }
// }


////////////// parmeterised constructor

// class Pen {
//     String color;
//     String type;

//     public void write(){
//         System.out.println("Write something");
//     }

//     public void info (){
//         System.out.println(this.color);
//         System.out.println(this.type);
//     }

//     Pen (String color , String type){
//         this.color=color;
//         this.type=type;
//     }

// }

// public class OOPS {
//     public static void main(String[] args) {
//         Pen p1=new Pen("red","ballpen");
//         p1.info();
//     }
// }



/////////////// copy constructor copy whole object

class Pen {
    String color;
    String type;

    public void write(){
        System.out.println("Write something");
    }

    public void info (){
        System.out.println(this.color);
        System.out.println(this.type);
    }

    Pen (){
        
    }

    Pen (Pen p2){
        this.color=p2.color;
        this.type=p2.type;
    }

}

public class OOPS {
    public static void main(String[] args) {
        Pen p1=new Pen();
        p1.color="red";
        p1.type="ball-pen";
        
        Pen p2=new Pen(p1);
        p2.info();
    }
}

