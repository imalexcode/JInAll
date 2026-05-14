public class T2_count_vowels_000818_B {
    public static int contaVogais2(String s_gZQbpC) {
        int c_EsMwyu = 0;
        for (int i = 0; i < s_gZQbpC.length(); i++) {
            char c_bSereg = Character.toLowerCase(s_gZQbpC.charAt(i));
            if (c_bSereg=='a'||c_bSereg=='e'||c_bSereg=='i'||c_bSereg=='o'||c_bSereg=='u') c_EsMwyu++;
        }
        return c_EsMwyu;
    }
}
