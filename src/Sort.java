import java.util.*;

public class Sort {
    public static void main(String[] args) {
        List<Integer> a=new ArrayList();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        System.out.println(a);
        Collections.sort(a,Collections.reverseOrder());
        for(Integer o: a){
            System.out.println(6*o);
        }

    }
}
