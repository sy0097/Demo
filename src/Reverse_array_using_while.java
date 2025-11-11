public class Reverse_array_using_while {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int b = a.length - 1;
        int c = 0;
        while (c < b) {
            int temp = a[c];
            a[c] = a[b];
            a[b] = temp;
            c++;
            b--;
        }
        for (int d : a) {
            System.out.println(d);
        }
    }
}