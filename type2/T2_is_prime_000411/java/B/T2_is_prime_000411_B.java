public class T2_is_prime_000411_B {
    public static boolean ehPrimo2(int n_LugHdM) {
        if (n_LugHdM <= 1) return false;
        for (int i = 2; i * i <= n_LugHdM; i++) {
            if (n_LugHdM % i == 0) return false;
        }
        return true;
    }
}
