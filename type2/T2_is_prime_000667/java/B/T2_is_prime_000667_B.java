public class T2_is_prime_000667_B {
    public static boolean ehPrimo2(int n_YVtkHF) {
        if (n_YVtkHF <= 1) return false;
        for (int i = 2; i * i <= n_YVtkHF; i++) {
            if (n_YVtkHF % i == 0) return false;
        }
        return true;
    }
}
