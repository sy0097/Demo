public class secondMax_array {
    public static void main(String[] args) {
        int a[] = {10, 20, 50, 80, 90, 85};
        int first = a[0];
        int second = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > first) {
                second = first;
                first = a[i];

            } else if (a[i] > second) {
                second = a[i];
            }

        }
        System.out.println(first);
        System.out.println(second);
    }
}
