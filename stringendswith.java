import java.util.Scanner;
public  class stringendswith {
public static void main(String[] args) {



    Scanner sc = new Scanner(System.in);
 System.out.println("enter a string");

 String name =  sc.nextLine();
 
System.out.println(name.endsWith("java"));

sc.close();

}
}