public class T2_is_prime_000207_B {
    public static boolean ehPrimo2(int n_IkKqAu) {
        if (n_IkKqAu <= 1) return false;
        for (int i = 2; i * i <= n_IkKqAu; i++) {
            if (n_IkKqAu % i == 0) return false;
        }
        return true;
    }
}
