import java.util.Scanner;

public class part2task10 {
    public static void main(String[] args){
        int x = 10;
        while( x >= 1){
            System.out.println(x);
            x--;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check +ve, -ve, or zero");
        int z = sc.nextInt();
        if(z==0){
            System.out.println("Zero");
        } else if (z>0) {
            System.out.println("+ve");
        }else {
            System.out.println("-ve");
        }

        System.out.println("Enter to check palindrome");
        String str = sc.next();
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }

        if (str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        System.out.print("Enter number of terms in Fibonacci series: ");
        int c = sc.nextInt();

        int fst = 0;
        int snd = 1;

        for (int a = 1; a <= c; a++) {
            System.out.print(fst + " ");

            int next = fst + snd;
            fst = snd;
            snd = next;
        }

    }
}
