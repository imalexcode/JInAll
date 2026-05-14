public class T2_is_prime_000895_B {
    public static boolean ehPrimo2(int n_jzMZqz) {
        if (n_jzMZqz <= 1) return false;
        for (int i = 2; i * i <= n_jzMZqz; i++) {
            if (n_jzMZqz % i == 0) return false;
        }
        return true;
    }
}
