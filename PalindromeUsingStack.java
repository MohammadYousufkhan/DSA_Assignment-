import java.util.Scanner;

public class PalindromeUsingStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack2 st = new Stack2();
        System.out.print("Enter String: ");
        String s = sc.nextLine();
        for (int i = 0; i < s.length(); i++) {
            st.push(s.charAt(i));
        }
        String result = "";
        while (!st.isEmpty()) {
            result += st.pop();
        }
        System.out.println("Palindrome : " + s.equals(result));
        sc.close();
    }
}
