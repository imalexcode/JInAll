public class T2_is_prime_000739_B {
    public static boolean ehPrimo2(int n_nhDmOA) {
        if (n_nhDmOA <= 1) return false;
        for (int i = 2; i * i <= n_nhDmOA; i++) {
            if (n_nhDmOA % i == 0) return false;
        }
        return true;
    }
}
