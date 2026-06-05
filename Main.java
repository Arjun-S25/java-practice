// code of variable length argument 
import java.util.*;;
public class Main{
    public static void main(String[] args) {
       // Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        // fun();
        //boolean ans = isarmstrong(n);
        //System.out.println(ans);

        for(int i =100; i<1000; i++){
            if(isarmstrong(i))
                System.out.println(i);
        }
    }
    
    static boolean isarmstrong (int n){
        int original = n;
        int sum = 0;
        while (n > 0) {
            int rem = n % 10;
            n = n / 10;
            sum = sum + rem * rem * rem;
        }
        return  sum == original;
            
        }
    
    


    static void fun(int ...v){
     System.out.println(Arrays.toString(v));

    }
}

