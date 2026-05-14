public class T2_is_prime_000907_B {
    public static boolean ehPrimo2(int n_fsoKxv) {
        if (n_fsoKxv <= 1) return false;
        for (int i = 2; i * i <= n_fsoKxv; i++) {
            if (n_fsoKxv % i == 0) return false;
        }
        return true;
    }
}
