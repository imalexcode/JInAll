public class T2_is_prime_000751_B {
    public static boolean ehPrimo2(int n_DunpRB) {
        if (n_DunpRB <= 1) return false;
        for (int i = 2; i * i <= n_DunpRB; i++) {
            if (n_DunpRB % i == 0) return false;
        }
        return true;
    }
}
