import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class Nomor4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka: ");
        int n = input.nextInt();

        int[] dataInput = new int[n];

        System.out.print("Masukkan " + n + " angka: ");
        for (int i = 0; i < n; i++) {
            dataInput[i] = input.nextInt();
        }

        System.out.print("Hasil Kode Rahasia: ");
        processSecuritySystem(dataInput);

        input.close();
    }

    public static void processSecuritySystem(int[] data) {

        Stack<Integer> mainStack = new Stack<>();

        for (int i = 0; i < data.length; i++) {

            mainStack.push(data[i]);

            int size = mainStack.size();
            int[] tempArray = new int[size];

            for (int j = 0; j < size; j++) {
                tempArray[j] = mainStack.pop();
            }

            Arrays.sort(tempArray);

            for (int j = 0; j < tempArray.length; j++) {
                mainStack.push(tempArray[j]);
            }
        }

        for (int i = 0; i < mainStack.size(); i++) {
            System.out.print(mainStack.get(i) + " ");
        }
    }
}