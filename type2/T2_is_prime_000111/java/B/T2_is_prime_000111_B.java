public class T2_is_prime_000111_B {
    public static boolean ehPrimo2(int n_UOVlSB) {
        if (n_UOVlSB <= 1) return false;
        for (int i = 2; i * i <= n_UOVlSB; i++) {
            if (n_UOVlSB % i == 0) return false;
        }
        return true;
    }
}
