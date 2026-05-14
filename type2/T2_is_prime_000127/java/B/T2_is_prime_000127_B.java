public class T2_is_prime_000127_B {
    public static boolean ehPrimo2(int n_jtdUew) {
        if (n_jtdUew <= 1) return false;
        for (int i = 2; i * i <= n_jtdUew; i++) {
            if (n_jtdUew % i == 0) return false;
        }
        return true;
    }
}
