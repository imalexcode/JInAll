public class T2_is_prime_000655_B {
    public static boolean ehPrimo2(int n_CIHgYn) {
        if (n_CIHgYn <= 1) return false;
        for (int i = 2; i * i <= n_CIHgYn; i++) {
            if (n_CIHgYn % i == 0) return false;
        }
        return true;
    }
}
