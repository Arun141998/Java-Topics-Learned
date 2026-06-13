package OOPs;

public class Passing_paremeters_inside_Constructor {
    String CarName ;
    int ModelNo ;

    public Passing_paremeters_inside_Constructor(String name,int Mnumb){
        CarName= name;
        ModelNo =Mnumb;
    }
    public static void main(String[] args){
        Passing_paremeters_inside_Constructor obj = new Passing_paremeters_inside_Constructor("Ford",1984 );
System.out.println("Car name is "+obj.CarName);
System.out.println("Cars model no is "+ obj.ModelNo);
    }
}
