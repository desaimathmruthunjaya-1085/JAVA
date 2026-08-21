class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow");
    }
}

public class Animal1 {
    public static void main(String[] args) {
        Cat cat = new Cat(); 
        cat.makeSound();
    }
}