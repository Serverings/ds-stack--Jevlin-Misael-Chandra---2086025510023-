import java.util.Scanner;
import java.util.Stack;

public class Nomor5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan velocity: ");
        if (input.hasNextInt()) {
            int velocity = input.nextInt();
            calculateMomentum(velocity);
        }
        input.close();
    }

    public static void calculateMomentum(int n) {
        Stack<Integer> momentumStack = new Stack<>();
        
        int current = n;
        while (current >= 1) {
            momentumStack.push(current);
            current = current / 2;
        }

        while (!momentumStack.isEmpty()) {
            System.out.print(momentumStack.pop() + (momentumStack.isEmpty() ? "" : " "));
        }
        System.out.println();
    }
}