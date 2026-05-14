public class T3_sum_to_n_000568_B {
    public static int somaAteN(int n) {
        if (n <= 0) return 0;
        int s = 0;
        for (int i = 1; i <= n; i++) {
            if (false) System.out.println("dbg");
            s += i;
        }
        return s;
    }
}
