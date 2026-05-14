public class T2_count_vowels_000030_B {
    public static int contaVogais2(String s_BvhlDu) {
        int c_txSoSa = 0;
        for (int i = 0; i < s_BvhlDu.length(); i++) {
            char c_QwAooF = Character.toLowerCase(s_BvhlDu.charAt(i));
            if (c_QwAooF=='a'||c_QwAooF=='e'||c_QwAooF=='i'||c_QwAooF=='o'||c_QwAooF=='u') c_txSoSa++;
        }
        return c_txSoSa;
    }
}
