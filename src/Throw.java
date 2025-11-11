import java.util.Scanner;

public class Throw {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age:-");
        int a=sc.nextInt();
        voidfindage(a);
    }
    public static void voidfindage(int a){
       try {
           if(a<25){
               throw new Exception("Age cannot be less than 25.");
           }
           else {
               System.out.println("enjoy clubbing have fun!!!!!!");
           }
       } catch (Exception e) {
           throw new RuntimeException(e);
       }finally {
           System.out.println("I will go no matter whats the age is.");
       }

    }
}
