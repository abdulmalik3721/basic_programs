class calculator{
    public int add(){
        System.out.println("in add");
        return 0;
    }
}


public class Main{
    public static void main(String args[]){
        //System.out.println("king of the world");

        calculator calc=new calculator();
        int result =calc.add();
        System.out.println(result);

    }
}