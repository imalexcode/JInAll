public class T2_is_prime_000143_B {
    public static boolean ehPrimo2(int n_AnZlkk) {
        if (n_AnZlkk <= 1) return false;
        for (int i = 2; i * i <= n_AnZlkk; i++) {
            if (n_AnZlkk % i == 0) return false;
        }
        return true;
    }
}
