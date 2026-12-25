class student{

    String name ;
    int age;
 student (String name, int age ) {



   
this.name= name;
this.age=age;


 }
 public static void main(String[] args) {
    student s1 = new student("rahul",18);
System.out.println(s1.name);
System.out.println(s1.age);
 }
}