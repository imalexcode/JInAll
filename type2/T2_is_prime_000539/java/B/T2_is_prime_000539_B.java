public class T2_is_prime_000539_B {
    public static boolean ehPrimo2(int n_zpmLex) {
        if (n_zpmLex <= 1) return false;
        for (int i = 2; i * i <= n_zpmLex; i++) {
            if (n_zpmLex % i == 0) return false;
        }
        return true;
    }
}
