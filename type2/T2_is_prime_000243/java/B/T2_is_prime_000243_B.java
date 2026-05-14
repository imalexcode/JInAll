public class T2_is_prime_000243_B {
    public static boolean ehPrimo2(int n_SFncuU) {
        if (n_SFncuU <= 1) return false;
        for (int i = 2; i * i <= n_SFncuU; i++) {
            if (n_SFncuU % i == 0) return false;
        }
        return true;
    }
}
