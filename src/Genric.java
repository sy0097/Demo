public class Genric {
    public static void main(String[] args) {

        System.out.println(Sum_Of_nos('Z', 'Y'));
        System.out.println(Sum_Of_nos("Anil","AMit"));
        System.out.println(Sum_Of_nos(10.32, 18.9));
        System.out.println(Sum_Of_nos(60,200));
    }
    static <T extends Comparable<T>> T Sum_Of_nos(T a, T b){
        T max=a;
        if(b.compareTo(max)>0){
            max=b;

        }
        return max;
    }
}
