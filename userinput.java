import java.util.Scanner;
public class userinput{
    public static void main(String[] ars){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name: ");
        String name=sc.nextLine();
        System.out.println("Enter age: ");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter College: ");
        String college=sc.nextLine();
        System.out.println("Enter name: "+name);
        System.out.println("Enter age: "+age);
        System.out.println("Enter College: "+college);

        }
}