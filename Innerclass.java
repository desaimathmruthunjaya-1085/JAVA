class Outer{
    void display(){
        int x=20;
    class Inner{
        void show(){
            System.out.println("value of x is: "+x);
        }
    }
    Inner i = new Inner();
    i.show();
}
}
public class Innerclass{
    public static void main(String[] args){
        Outer o = new Outer();
        o.display();
    }
}