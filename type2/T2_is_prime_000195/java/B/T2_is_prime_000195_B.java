public class T2_is_prime_000195_B {
    public static boolean ehPrimo2(int n_isLgnP) {
        if (n_isLgnP <= 1) return false;
        for (int i = 2; i * i <= n_isLgnP; i++) {
            if (n_isLgnP % i == 0) return false;
        }
        return true;
    }
}
