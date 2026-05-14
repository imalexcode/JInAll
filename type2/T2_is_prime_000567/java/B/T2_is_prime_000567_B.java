public class T2_is_prime_000567_B {
    public static boolean ehPrimo2(int n_nzjDby) {
        if (n_nzjDby <= 1) return false;
        for (int i = 2; i * i <= n_nzjDby; i++) {
            if (n_nzjDby % i == 0) return false;
        }
        return true;
    }
}
