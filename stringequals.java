import java.util.Scanner;


public class stringequals {
    public static void main(String[] args) {
        
Scanner Sc = new Scanner(System.in);

System.out.println("enter first string");
String name1 = Sc.nextLine();
System.out.println("enter second string");

String name2 = Sc.nextLine();

System.out.println(name1.equals(name2));
Sc.close();


    }
}
