public class T2_is_prime_000559_B {
    public static boolean ehPrimo2(int n_GSANDk) {
        if (n_GSANDk <= 1) return false;
        for (int i = 2; i * i <= n_GSANDk; i++) {
            if (n_GSANDk % i == 0) return false;
        }
        return true;
    }
}
