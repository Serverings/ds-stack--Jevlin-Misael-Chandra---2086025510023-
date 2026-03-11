import java.util.*;

public class Nomor3 {

    static String buildSingle(int n) {
        if (n == 1) return "1";
        String bits = Integer.toBinaryString(n);
        StringBuilder instr = new StringBuilder("1");
        for (int i = 1; i < bits.length(); i++) {
            instr.append("d+");
            if (bits.charAt(i) == '1') {
                instr.append("1+");
            }
        }
        return instr.toString();
    }

    static int plusCount(int n) {
        if (n <= 1) return 0;
        String bits = Integer.toBinaryString(n);
        int count = bits.length() - 1;
        for (int i = 1; i < bits.length(); i++) {
            if (bits.charAt(i) == '1') count++;
        }
        return count;
    }

    static String solve(int[] targets) {
        int n = targets.length;
        int[] buildValues = Arrays.copyOf(targets, n);

        for (int iter = 0; iter < 100; iter++) {
            int[] plusCounts = new int[n];
            for (int i = 0; i < n; i++) {
                plusCounts[i] = plusCount(buildValues[i]);
            }

            int[] newBuild = new int[n];
            for (int i = 0; i < n; i++) {
                int inflation = 0;
                for (int j = i + 1; j < n; j++) {
                    inflation += plusCounts[j];
                }
                newBuild[i] = targets[i] + inflation;
            }

            if (Arrays.equals(newBuild, buildValues)) break;
            buildValues = newBuild;
        }

        StringBuilder result = new StringBuilder();
        for (int v : buildValues) {
            result.append(buildSingle(v));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] targets = new int[n];
        for (int i = 0; i < n; i++) targets[i] = sc.nextInt();
        System.out.println(solve(targets));
    }
} 