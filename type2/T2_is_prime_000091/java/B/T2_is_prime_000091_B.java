public class T2_is_prime_000091_B {
    public static boolean ehPrimo2(int n_uVOCLl) {
        if (n_uVOCLl <= 1) return false;
        for (int i = 2; i * i <= n_uVOCLl; i++) {
            if (n_uVOCLl % i == 0) return false;
        }
        return true;
    }
}
