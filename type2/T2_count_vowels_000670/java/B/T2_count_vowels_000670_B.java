public class T2_count_vowels_000670_B {
    public static int contaVogais2(String s_UiHWzs) {
        int c_pPRLGP = 0;
        for (int i = 0; i < s_UiHWzs.length(); i++) {
            char c_MpRsFf = Character.toLowerCase(s_UiHWzs.charAt(i));
            if (c_MpRsFf=='a'||c_MpRsFf=='e'||c_MpRsFf=='i'||c_MpRsFf=='o'||c_MpRsFf=='u') c_pPRLGP++;
        }
        return c_pPRLGP;
    }
}
