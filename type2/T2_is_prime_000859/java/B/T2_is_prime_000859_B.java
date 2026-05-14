public class T2_is_prime_000859_B {
    public static boolean ehPrimo2(int n_YWmnrj) {
        if (n_YWmnrj <= 1) return false;
        for (int i = 2; i * i <= n_YWmnrj; i++) {
            if (n_YWmnrj % i == 0) return false;
        }
        return true;
    }
}
