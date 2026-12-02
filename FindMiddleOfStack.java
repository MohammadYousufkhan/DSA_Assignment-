public class FindMiddleOfStack {
    public static void main(String[] args) {
        Stack a = new Stack();
        a.push(10);
        a.push(-5);
        a.push(0);
        a.push(-7);
        a.push(50);
        a.push(60);
        a.display();
        Node slow = a.top;
        Node fast = a.top;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("Middle element : " + slow.data);
    }
}
