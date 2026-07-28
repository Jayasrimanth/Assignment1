import java.util.Scanner;

public class part2task4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Day");
        System.out.println("1:Monday, 2:Tuesday, 3:Wednesday, 4:Thursday, 5:Friday, 6:Weekend");
        int day = sc.nextInt();
        switch (day){
            case(1) -> System.out.println("Java");
            case(2) -> System.out.println("Python");
            case(3) -> System.out.println("DBMS");
            case(4) -> System.out.println("OS");
            case(5) -> System.out.println("Revision");
            case(6) -> System.out.println("Sleep");
        }
    }
}
