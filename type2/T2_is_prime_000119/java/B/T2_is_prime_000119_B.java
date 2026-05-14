public class T2_is_prime_000119_B {
    public static boolean ehPrimo2(int n_pXdNmR) {
        if (n_pXdNmR <= 1) return false;
        for (int i = 2; i * i <= n_pXdNmR; i++) {
            if (n_pXdNmR % i == 0) return false;
        }
        return true;
    }
}
