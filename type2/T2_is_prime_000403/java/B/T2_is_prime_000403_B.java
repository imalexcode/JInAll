public class T2_is_prime_000403_B {
    public static boolean ehPrimo2(int n_hJIfgi) {
        if (n_hJIfgi <= 1) return false;
        for (int i = 2; i * i <= n_hJIfgi; i++) {
            if (n_hJIfgi % i == 0) return false;
        }
        return true;
    }
}
