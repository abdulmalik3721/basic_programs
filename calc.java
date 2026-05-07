import java.util.Scanner;
public class calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("** Choose Options **");

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int option=sc.nextInt();

        if(option==1){
            System.out.println("Addition");
            System.out.println("Enter no. 1 ");
            int a=sc.nextInt();
            System.out.println("Enter no. 2");
            int b=sc.nextInt();

            int sum=a+b;
            System.out.println("Sum: " + sum);
        }
        else if(option==2){
            
            System.out.println("Subtraction");
            System.out.println("Enter no. 1 ");
            int a=sc.nextInt();
            System.out.println("Enter no. 2");
            int b=sc.nextInt();
            if(a<0 && b<0){
                System.out.println("wrong input");
            }
            else{
                int sum=a-b;
            System.out.println("Subtraction: " + sum);
            }

            }
            else if(option==3){
                System.out.println("Multiplication");
            System.out.println("Enter no. 1 ");
            int a=sc.nextInt();
            System.out.println("Enter no. 2");
            int b=sc.nextInt();

            int mulitplication=a*b;
            System.out.println("Multiplication: " + mulitplication);
            }
            else if(option==4){
                System.out.println("Division");
            System.out.println("Enter no. 1 ");
            int a=sc.nextInt();
            System.out.println("Enter no. 2");
            int b=sc.nextInt();
            if(a>b){
                int division=a/b;
                System.out.println("division: " + division);
            }
            else{
                System.out.println("infinite");
            }

        
            }
            else{
                System.out.println("choose correct option");
            }


        
    }
    
}
