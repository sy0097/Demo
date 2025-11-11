
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class List_01 {
    public static void main(String[] args) {
        List frutis=List.of("Orange , Apple, banana ,Watermelon, musk melon");
        System.out.println(frutis);
        List arraylist= new ArrayList();
        //System.out.println(frutis);
        arraylist.add("Promod");
        arraylist.add(12);
        arraylist.add(78.90);
        arraylist.add("Promod");
        System.out.println(arraylist.size());
        System.out.println(arraylist.indexOf(12));
        System.out.println(arraylist.lastIndexOf("Promod"));
        System.out.println(arraylist);
        for(int i=0;i<arraylist.size();i++){
            System.out.println(arraylist.get(i));

        }
        for(Object o: arraylist){
            System.out.println(o);
        }
        Iterator i=arraylist.iterator();
        while (i.hasNext()){
            System.out.println(i.next());
        }

    }
}
