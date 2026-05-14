public class T2_is_prime_000187_B {
    public static boolean ehPrimo2(int n_YKMJgY) {
        if (n_YKMJgY <= 1) return false;
        for (int i = 2; i * i <= n_YKMJgY; i++) {
            if (n_YKMJgY % i == 0) return false;
        }
        return true;
    }
}
