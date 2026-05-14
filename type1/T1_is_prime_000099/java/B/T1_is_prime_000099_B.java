  public class T1_is_prime_000099_B {
  public static boolean ehPrimo(int n) {
if (n <= 1) return false; /* same */
for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false; /* same */
    }
        return true; /* ok */
    }

  }
