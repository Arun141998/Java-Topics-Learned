package OOPs.Inheritance;

public class Animal {
    public void Eat(){
        System.out.println("Animal eating");
    }
}
class Dog extends Animal{
    public void Bark(){
        System.out.println("Bow Bow");
    }
    public static void main(String[] args){
        Dog dogobj = new Dog();
        dogobj.Eat();
        dogobj.Bark();
    }
}