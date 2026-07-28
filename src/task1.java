import java.util.Scanner;

public class task1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        int length = String.valueOf(num).length();
        int sum = 0;
        for(int i=0;i<=length;i++){
            sum += num%10;
            num = num%10;
        }
        System.out.println(sum);
    }
}
