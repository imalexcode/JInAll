public class T2_is_prime_000871_B {
    public static boolean ehPrimo2(int n_FdXKao) {
        if (n_FdXKao <= 1) return false;
        for (int i = 2; i * i <= n_FdXKao; i++) {
            if (n_FdXKao % i == 0) return false;
        }
        return true;
    }
}
