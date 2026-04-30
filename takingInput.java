import java.util.Scanner;
public class takingInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your age: ");

        int age=sc.nextInt();

        if(age>=18){
            System.out.print("You can drive");

        }
        else if (age<=60){
            System.out.print("you can't drive");
        }
        else{
            System.out.println("you can never drive");
        }



    }
    
}
