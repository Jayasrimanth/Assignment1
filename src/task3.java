import java.util.Scanner;

public class task3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        int length = String.valueOf(num).length();
        int even = 0,odd = 0;
        for(int i = 1;i<=length;i++){
            if(num%2==0) {
                even++;
                num = num / 10;
            }else{
                odd++;
                num = num/10;
            }
        }
        System.out.println("Odd ->"+odd+", Even ->"+even);
    }
}
