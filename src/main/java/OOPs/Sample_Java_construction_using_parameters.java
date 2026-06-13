package OOPs;

public class Sample_Java_construction_using_parameters {
    int age ;
    String DOB;
    String name;
    public Sample_Java_construction_using_parameters(String dob, int age, String namee){
        this.age= age;
        this.DOB=dob;
        this.name = namee;
    }
    public static void main(String[] args){
        Sample_Java_construction_using_parameters obj = new Sample_Java_construction_using_parameters("15-02-12",25,"Ram");
    System.out.println("Name is "+obj.name );
        System.out.println("DOB is "+obj.DOB );
        System.out.println("Age is "+obj.age );
    }

}
