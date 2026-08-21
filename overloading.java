class OL{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    void display(){
        System.out.println("this is basic calculation");
    }
    class OL1 extends OL{
        @Override
        void display(){
            System.out.println("this is advanced calculation");
        }
    }
}
public class overloading{
public static void main(String[] args){
    OL obj = new OL();
    OL.OL1 obj1 = obj.new OL1();
    obj.display();
    System.out.println("Sum of 2 integers: " + obj.add(10, 20));
    System.out.println("Sum of 3 integers: " + obj.add(10, 20, 30));
    System.out.println("Sum of 2 doubles: " + obj.add(10.5, 20.5));
    obj1.display();
}
}
