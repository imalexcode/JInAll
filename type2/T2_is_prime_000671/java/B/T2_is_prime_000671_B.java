public class T2_is_prime_000671_B {
    public static boolean ehPrimo2(int n_IoQnGx) {
        if (n_IoQnGx <= 1) return false;
        for (int i = 2; i * i <= n_IoQnGx; i++) {
            if (n_IoQnGx % i == 0) return false;
        }
        return true;
    }
}
