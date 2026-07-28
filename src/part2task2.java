import java.util.Scanner;

public class part2task2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        int opt = 0;
        if (marks>=90) {
            opt = 1;
        } else if (marks>=75) {
            opt = 2;
        } else if (marks>=60) {
            opt = 3;
        }else{
            opt = 4;
        }
        switch (opt){
            case (1) -> System.out.println("Grade : A");
            case (2) -> System.out.println("Grade : B");
            case (3) -> System.out.println("Grade : C");
            case (4) -> System.out.println("Grade : Fail");

            }
        }
    }
// Still need to optimise