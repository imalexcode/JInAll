public class T2_is_prime_000087_B {
    public static boolean ehPrimo2(int n_kvSXik) {
        if (n_kvSXik <= 1) return false;
        for (int i = 2; i * i <= n_kvSXik; i++) {
            if (n_kvSXik % i == 0) return false;
        }
        return true;
    }
}
