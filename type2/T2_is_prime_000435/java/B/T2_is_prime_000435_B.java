public class T2_is_prime_000435_B {
    public static boolean ehPrimo2(int n_lKTGQQ) {
        if (n_lKTGQQ <= 1) return false;
        for (int i = 2; i * i <= n_lKTGQQ; i++) {
            if (n_lKTGQQ % i == 0) return false;
        }
        return true;
    }
}
