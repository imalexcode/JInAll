public class T2_is_prime_000679_B {
    public static boolean ehPrimo2(int n_pHPveD) {
        if (n_pHPveD <= 1) return false;
        for (int i = 2; i * i <= n_pHPveD; i++) {
            if (n_pHPveD % i == 0) return false;
        }
        return true;
    }
}
