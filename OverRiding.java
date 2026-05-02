class A{
    void  add(int a,int b){
        System.out.println("Total from A:"+(a+b));

    }
}
class B extends A{
    void aad(int a,int b){
        super.add(a,b);
        System.out.println("Total from B:"+(a+b));
    }
}
public class OverRiding {
    public static void main(String[] args) {
        A b = new A();
        b.add(10, 20);
    }


    
}
