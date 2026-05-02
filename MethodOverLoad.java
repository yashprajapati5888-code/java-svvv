public class MethodOverLoad {
    static int add(int a,int b){
        return a+b;
    }
    static int add(int a,int b,int c){
        return a+b+c;
    }
    static double add(double a, double b){
        return (int)(a+b);

    }
    public static void main(String[] args) {
        System.out.println(add(10,20));
        System.out.println(add(10.1,20.1));
         System.out.println(add(10,20,30));
    }
    }
    
