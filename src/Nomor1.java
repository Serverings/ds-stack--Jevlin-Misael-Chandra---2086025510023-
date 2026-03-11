import java.util.Scanner;
import java.util.Stack;

public class Nomor1 {

    public static boolean is_balanced(String s) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // jika bracket buka
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }

            // jika bracket tutup
            else if (c == ')' || c == '}' || c == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bracket: ");
        String s = input.nextLine();

        if (is_balanced(s)) {
            System.out.println("Setara");
        } else {
            System.out.println("Tidak Setara");
        }

        input.close();
    }
}