package OOPs.Polymorphysm;

public class Animal {
    public void animal() {
        System.out.println("animal Sound");
    }
}
    class pigsound extends Animal{
        public void animal(){
            System.out.println("Wee Wee");
        }
    }
    class dogsound extends Animal{
        public void animal(){
            System.out.println("Bow Bow");
        }
    }
    class main{
        public static void main(String[] args){
            Animal myanimal = new Animal();
            Animal mypig = new pigsound();
            Animal mydog = new dogsound();
            myanimal.animal();
            mypig.animal();
            mydog.animal();
        }
    }



