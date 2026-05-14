public class T3_sum_to_n_000564_B {
    public static int somaAteN(int n) {
        if (n <= 0) return 0;
        int s = 0;
        for (int i = 1; i <= n; i++) {
            s += i;
        }
        return s;
    }
}
