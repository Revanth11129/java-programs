
import java.util.Scanner;

public class str {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
System.out.println("enter your name ");
String name = sc.nextLine();
System.out.println("enter your age");
String age = sc.nextLine();

System.out.println("length " + name.length()   );
System.out.println(age);
System.out.println("hello"+name +age);
sc.close();


    }

}



