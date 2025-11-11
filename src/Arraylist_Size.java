import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Arraylist_Size {

    public static void main(String[] args) {
        List a=new ArrayList();
        a.add(91);
        a.add(92);
        a.add(83);
        a.add(89);
        a.add(78);
        a.add(99);
        Collections.sort(a);
        System.out.println(a);

    }
}
