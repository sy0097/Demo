
import java.security.PublicKey;
import java.sql.SQLOutput;
import java.util.*;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String a = sc.nextLine();
        eachwordsrev(a);

    }

    public static void eachwordsrev(String a){
            String b[]=a.split(" ");
            String rev="";
            for(int i=0;i<b.length;i++){
                String revstr="";
                char ch;
                String c=b[i];

                for (int j=0;j<c.length();j++){
                    ch=c.charAt(j);
                    revstr=ch+revstr;
                }
                rev=rev+revstr+" ";
            }

        System.out.println(rev);

    }
}