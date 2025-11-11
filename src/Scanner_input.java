import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Scanner_input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<String> a= new ArrayList();
        String input="Y";
        while (input.equalsIgnoreCase("Y")){
            System.out.println("Enter the name:-");
            String name=sc.nextLine();
            a.add(name);
            System.out.println("Do you want to add another name");
            input=sc.nextLine();
        }

        for (Object o : a){
            System.out.println(o);
        }
    }
}
