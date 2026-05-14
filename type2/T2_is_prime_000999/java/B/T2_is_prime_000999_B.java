public class T2_is_prime_000999_B {
    public static boolean ehPrimo2(int n_nImucj) {
        if (n_nImucj <= 1) return false;
        for (int i = 2; i * i <= n_nImucj; i++) {
            if (n_nImucj % i == 0) return false;
        }
        return true;
    }
}
