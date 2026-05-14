public class T2_is_prime_000799_B {
    public static boolean ehPrimo2(int n_JmurPD) {
        if (n_JmurPD <= 1) return false;
        for (int i = 2; i * i <= n_JmurPD; i++) {
            if (n_JmurPD % i == 0) return false;
        }
        return true;
    }
}
