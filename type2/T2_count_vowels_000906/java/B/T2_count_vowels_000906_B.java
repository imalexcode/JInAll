public class T2_count_vowels_000906_B {
    public static int contaVogais2(String s_gLKxnR) {
        int c_NKqTXt = 0;
        for (int i = 0; i < s_gLKxnR.length(); i++) {
            char c_fOiMBM = Character.toLowerCase(s_gLKxnR.charAt(i));
            if (c_fOiMBM=='a'||c_fOiMBM=='e'||c_fOiMBM=='i'||c_fOiMBM=='o'||c_fOiMBM=='u') c_NKqTXt++;
        }
        return c_NKqTXt;
    }
}
