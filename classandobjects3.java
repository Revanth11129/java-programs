class Student {

    String brand  ;
    int price;
   void display() {

    System.out.println(brand+ " price is "+price);
   }
   public static void main(String[] args) {
    
    Student s1 = new Student();
   Student s2 = new Student();

   s1.brand = "nothing";
   s1.price = 30000;

   s2.brand= "samsung";
   s2.price= 50000;


   s1.display();
   s2.display();


   }
}