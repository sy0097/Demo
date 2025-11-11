import java.util.Stack;

public class Stack_notes {
    public static void main(String[] args) {
        Stack s=new Stack();
        s.add("Amit");
        s.add("Neha");
        s.add("Prabhu");
        System.out.println(s);
        System.out.println(s.size());
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.add("snehal"));
        s.add("Vijay");
        s.add("Kiran");
        s.add("kiran");
        System.out.println(s.get(0));
        System.out.println(s.get(1));
    }
}
