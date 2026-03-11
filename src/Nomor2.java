import java.util.Scanner;
import java.util.Stack;

public class Nomor2 {

    public static int evaluate_rpn(String[] tokens) {

        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/")) {

                if (stack.size() < 2) {
                    throw new RuntimeException("Ekspresi RPN tidak valid");
                }

                int b = stack.pop();
                int a = stack.pop();

                int result = 0;

                if (token.equals("+")) result = a + b;
                else if (token.equals("-")) result = a - b;
                else if (token.equals("*")) result = a * b;
                else if (token.equals("/")) result = a / b;

                stack.push(result);

            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        if (stack.size() != 1) {
            throw new RuntimeException("Ekspresi RPN tidak valid");
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan RPN expression (pisahkan dengan spasi):");
        String line = input.nextLine();

        String[] tokens = line.split(" ");

        try {
            int result = evaluate_rpn(tokens);
            System.out.println("Hasil: " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        input.close();
    }
}