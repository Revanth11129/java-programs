class Mobile{

String brand = "nothing";

public static void main(String[] args) {
    
    Mobile m1 = new Mobile();
    Mobile m2  = m1;

    m2.brand="samsung";


    System.out.println(m1.brand);
    System.out.println(m2.brand);
}

}