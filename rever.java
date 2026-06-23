import java.util.*;
class Main {
    public static void main(String[] args) {
        System.out.println("Reverse Number");
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        int rev = 0;
        while(n >0){
            int dig = n % 10;
            rev = rev * 10 + dig;
            n = n/10;
        }
        System.out.println(rev);
           sc.close();
    }
    
}