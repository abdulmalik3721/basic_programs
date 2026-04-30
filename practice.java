class Computer{
    public void playMusic(){
        System.out.println("Music Playing");
    }

    public String getMeAPen(){
        return "Pen";
    }


}

public class practice {
    public static void main(String[] args) {
        
        Computer com=new Computer();
        com.playMusic();
       String str= com.getMeAPen();
       System.out.println(str);

       for(int i=0;i<=5;i++){
        System.out.println((int)Math.random()*10);
       }

    }
    
}
