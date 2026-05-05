import java.util.Scanner;
public class palindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        int original =num;
        int r=0;
        while(num>0){
            int remainder=num%10;
            r=r*10+remainder;
            num=num/10;
            
        }
        if(r==original){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}