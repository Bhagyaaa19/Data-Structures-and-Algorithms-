public class Recursion2 {
    
    public static int factorial2(int n){
        if( n == 0 || n == 1){
            return 1;
        }
        else{
            return n*factorial2(n-1);
        }
    }

    public int fibonacci2(int n){
        if (n ==1 || n ==2){
            return 1;
        }
        else{
            return fibonacci2(n-1) + fibonacci2(n-2);
        }
    }


    public static void main (String[]args){
        System.out.println(factorial2(4));
    }
}
