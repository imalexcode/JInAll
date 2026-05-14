public class T2_is_prime_000275_B {
    public static boolean ehPrimo2(int n_AzjINr) {
        if (n_AzjINr <= 1) return false;
        for (int i = 2; i * i <= n_AzjINr; i++) {
            if (n_AzjINr % i == 0) return false;
        }
        return true;
    }
}
