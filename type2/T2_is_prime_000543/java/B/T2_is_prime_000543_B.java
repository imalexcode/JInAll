public class T2_is_prime_000543_B {
    public static boolean ehPrimo2(int n_UyOHTI) {
        if (n_UyOHTI <= 1) return false;
        for (int i = 2; i * i <= n_UyOHTI; i++) {
            if (n_UyOHTI % i == 0) return false;
        }
        return true;
    }
}
