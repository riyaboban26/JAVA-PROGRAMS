import java.util.Scanner;
public class Info {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name= sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc. nextInt();
        sc.close();

        System.out.println("Hello "+ name);
        System.out.println("You are "+ age + " iyears old");

    }
}