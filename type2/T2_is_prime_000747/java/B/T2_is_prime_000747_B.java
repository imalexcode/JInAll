public class T2_is_prime_000747_B {
    public static boolean ehPrimo2(int n_RhsghB) {
        if (n_RhsghB <= 1) return false;
        for (int i = 2; i * i <= n_RhsghB; i++) {
            if (n_RhsghB % i == 0) return false;
        }
        return true;
    }
}
