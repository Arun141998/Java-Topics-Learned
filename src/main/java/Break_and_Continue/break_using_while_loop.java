package Break_and_Continue;

public class break_using_while_loop {
    public static void main(String[] args) {
        int i = 0;
        while (i < 4) {
            if (i == 2) {
                break;
            }
            i++;
            System.out.println(i);
        }
       // System.out.println(i);
    }
}
