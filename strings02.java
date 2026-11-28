import java.util.Scanner;

public class strings02{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name ");
        String name = sc.nextLine();

        
System.out.println("  " + name.toUpperCase());
System.out.println("  " + name.toLowerCase());

        sc.close();



    }
}