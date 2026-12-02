public class Stack2 {
    CharNode top;

    Stack2() {
        top = null;
    }

    void push(char data) {
        CharNode cn = new CharNode(data);
        if (top == null) {
            top = cn;
            return;
        }
        cn.next = top;
        top = cn;
    }

    char pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return '\0';
        }
        char ch = top.data;
        top = top.next;
        return ch;
    }

    boolean isEmpty() {
        return top == null;
    }

    void display() {
        CharNode temp = top;
        while (temp != null) {
            System.out.print(temp.data);
            temp = temp.next;
        }
    }
}
