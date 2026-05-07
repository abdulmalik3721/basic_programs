import java.util.Scanner;
public class switches{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int a=sc.nextInt();
        switch(a){
            case 1,2,3,4,5: System.out.println("you chose between 1 and 5");
            break;
            case 6,7,8,9,10: System.out.println("you chose between 6 and 10");
            break ;
            default: System.out.println("out of bound");
        }
    }
}