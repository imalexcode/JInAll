public class T2_count_vowels_000190_B {
    public static int contaVogais2(String s_wVAiXg) {
        int c_nGGMmP = 0;
        for (int i = 0; i < s_wVAiXg.length(); i++) {
            char c_IgekzL = Character.toLowerCase(s_wVAiXg.charAt(i));
            if (c_IgekzL=='a'||c_IgekzL=='e'||c_IgekzL=='i'||c_IgekzL=='o'||c_IgekzL=='u') c_nGGMmP++;
        }
        return c_nGGMmP;
    }
}
