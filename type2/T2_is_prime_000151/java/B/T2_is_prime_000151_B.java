public class T2_is_prime_000151_B {
    public static boolean ehPrimo2(int n_fLUmQu) {
        if (n_fLUmQu <= 1) return false;
        for (int i = 2; i * i <= n_fLUmQu; i++) {
            if (n_fLUmQu % i == 0) return false;
        }
        return true;
    }
}
