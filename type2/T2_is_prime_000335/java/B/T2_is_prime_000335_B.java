public class T2_is_prime_000335_B {
    public static boolean ehPrimo2(int n_yfiOff) {
        if (n_yfiOff <= 1) return false;
        for (int i = 2; i * i <= n_yfiOff; i++) {
            if (n_yfiOff % i == 0) return false;
        }
        return true;
    }
}
