public class T2_is_prime_000555_B {
    public static boolean ehPrimo2(int n_FrNJuI) {
        if (n_FrNJuI <= 1) return false;
        for (int i = 2; i * i <= n_FrNJuI; i++) {
            if (n_FrNJuI % i == 0) return false;
        }
        return true;
    }
}
