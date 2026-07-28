import java.util.Scanner;

public class task4 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter empId");
        int empid = sc.nextInt();
        System.out.println("Enter empname");
        String empname = sc.next();
        System.out.println("Enter salary");
        int salary = sc.nextInt();

        System.out.println("Select 1 to display the detailes, Select 2 for exit");
        int i = sc.nextInt();
        if(i==1){
            System.out.println("Employee Name :"+empname);
            System.out.println("Employee Id :"+empid);
            System.out.println("Employee Salary :"+salary);
        }else{
            System.out.println("Happy Logout");
        }

    }
}
