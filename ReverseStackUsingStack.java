public class ReverseStackUsingStack {
    public static void main(String[] args) {

        Stack a = new Stack();
        Stack b = new Stack();
        System.out.println("Stack A : ");
        a.push(10);
        a.push(15);
        a.push(20);
        a.push(25);
        System.out.println("Stack B : ");
        while (!a.isEmpty()) {
            b.push(a.pop());
        }
        System.out.print("Display reversed Stack : ");
        b.display();

    }
}
