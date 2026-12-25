class bankaccount{
 private String name;
 private double balance;


public void setname(String a){
name = a;

}
public String getname(){
return name;
}
public void setbalance(double b){
    balance=b;

}
public double getbalance( ){
    return balance;

}
public static void main(String[] args) {
    bankaccount s1 = new bankaccount();
    s1.setname("rahul");
    s1.setbalance(1000000);

    System.out.println(s1.getname());
    System.out.println(s1.getbalance());
}
}