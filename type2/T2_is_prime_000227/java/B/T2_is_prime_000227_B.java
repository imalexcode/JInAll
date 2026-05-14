public class T2_is_prime_000227_B {
    public static boolean ehPrimo2(int n_ROYiby) {
        if (n_ROYiby <= 1) return false;
        for (int i = 2; i * i <= n_ROYiby; i++) {
            if (n_ROYiby % i == 0) return false;
        }
        return true;
    }
}
