public class T2_is_prime_000779_B {
    public static boolean ehPrimo2(int n_FdhtEB) {
        if (n_FdhtEB <= 1) return false;
        for (int i = 2; i * i <= n_FdhtEB; i++) {
            if (n_FdhtEB % i == 0) return false;
        }
        return true;
    }
}
