public class T2_is_prime_000975_B {
    public static boolean ehPrimo2(int n_rvWIcL) {
        if (n_rvWIcL <= 1) return false;
        for (int i = 2; i * i <= n_rvWIcL; i++) {
            if (n_rvWIcL % i == 0) return false;
        }
        return true;
    }
}
