import java.util.Scanner;
public class terr{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();

        String ret=(name.equals("Sheraf"))?"Hi you are lucky you may have GF":"Hi you are unlucky you may not have a GF";
        System.out.println(ret);


    }
}