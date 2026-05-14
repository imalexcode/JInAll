public class T2_is_prime_000735_B {
    public static boolean ehPrimo2(int n_NfkrxJ) {
        if (n_NfkrxJ <= 1) return false;
        for (int i = 2; i * i <= n_NfkrxJ; i++) {
            if (n_NfkrxJ % i == 0) return false;
        }
        return true;
    }
}
