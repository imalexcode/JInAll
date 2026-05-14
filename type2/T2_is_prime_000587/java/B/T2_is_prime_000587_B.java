public class T2_is_prime_000587_B {
    public static boolean ehPrimo2(int n_slJReY) {
        if (n_slJReY <= 1) return false;
        for (int i = 2; i * i <= n_slJReY; i++) {
            if (n_slJReY % i == 0) return false;
        }
        return true;
    }
}
