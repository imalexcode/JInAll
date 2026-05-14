public class T2_is_prime_000731_B {
    public static boolean ehPrimo2(int n_yNwzaD) {
        if (n_yNwzaD <= 1) return false;
        for (int i = 2; i * i <= n_yNwzaD; i++) {
            if (n_yNwzaD % i == 0) return false;
        }
        return true;
    }
}
