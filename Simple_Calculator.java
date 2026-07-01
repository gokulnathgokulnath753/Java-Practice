import java.util.Scanner;
public class Simple_Calculator{
    public static void main(String[] args){
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice: ");
        int choice=sc.nextInt();
        System.out.println("Enter a firstnumber: ");
        int num1=sc.nextInt();
        System.out.println("Enter a secondnumber: ");
        int num2=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Addition: "+(num1+num2));
                break;
            case 2:
                System.out.println("Subtraction: "+(num1-num2));
                break;
            case 3:
                System.out.println("Multiplication: "+(num1*num2));
                break;
            case 4:
                System.out.println("Division: "+(num1/num2));
                break;
            default:
                System.out.println("Invalid choice");
        }    }
}