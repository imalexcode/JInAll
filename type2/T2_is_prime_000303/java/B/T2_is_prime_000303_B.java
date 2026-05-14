public class T2_is_prime_000303_B {
    public static boolean ehPrimo2(int n_EZhlLC) {
        if (n_EZhlLC <= 1) return false;
        for (int i = 2; i * i <= n_EZhlLC; i++) {
            if (n_EZhlLC % i == 0) return false;
        }
        return true;
    }
}
