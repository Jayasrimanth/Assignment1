import java.util.Scanner;

public class task2 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        int length = String.valueOf(num).length();

        String newNum = "";

        for(int i = 1;i<=length;i++){
            newNum = newNum+num%10;
            num = num / 10;
        }
        System.out.println(newNum);
    }
}
