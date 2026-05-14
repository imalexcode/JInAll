public class T2_is_prime_000355_B {
    public static boolean ehPrimo2(int n_aphdsd) {
        if (n_aphdsd <= 1) return false;
        for (int i = 2; i * i <= n_aphdsd; i++) {
            if (n_aphdsd % i == 0) return false;
        }
        return true;
    }
}
