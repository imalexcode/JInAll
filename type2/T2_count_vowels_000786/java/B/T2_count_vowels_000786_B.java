public class T2_count_vowels_000786_B {
    public static int contaVogais2(String s_mKrdQp) {
        int c_BbIVQd = 0;
        for (int i = 0; i < s_mKrdQp.length(); i++) {
            char c_pCWNhW = Character.toLowerCase(s_mKrdQp.charAt(i));
            if (c_pCWNhW=='a'||c_pCWNhW=='e'||c_pCWNhW=='i'||c_pCWNhW=='o'||c_pCWNhW=='u') c_BbIVQd++;
        }
        return c_BbIVQd;
    }
}
