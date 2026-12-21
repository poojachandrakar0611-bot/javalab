import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            st.push(ch);
        }

        String ans = "";

        while (!st.isEmpty()) {
            ans += st.pop();
        }

        System.out.println(ans);
    }
}