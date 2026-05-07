import java.util.Scanner;
public class whle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int a=sc.nextInt();
        while(a>=20 && a<=100){
            System.out.println("you are great");
            a++;
        }
    }
    
}
