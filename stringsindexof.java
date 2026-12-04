
import java.util.Scanner;

public class stringsindexof {
    public static void main(String[] args) {
   
Scanner Sc = new Scanner(System.in);

        System.out.println("enter a string");
        System.out.println("enter a character");
   
        String s = Sc.nextLine();


char ch = Sc.next().charAt(0);


System.out.println(s.indexOf(ch));


Sc.close();

    }
}
