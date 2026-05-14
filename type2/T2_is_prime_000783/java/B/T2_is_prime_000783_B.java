public class T2_is_prime_000783_B {
    public static boolean ehPrimo2(int n_LKcIQF) {
        if (n_LKcIQF <= 1) return false;
        for (int i = 2; i * i <= n_LKcIQF; i++) {
            if (n_LKcIQF % i == 0) return false;
        }
        return true;
    }
}
