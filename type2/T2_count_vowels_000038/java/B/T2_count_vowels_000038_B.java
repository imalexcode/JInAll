public class T2_count_vowels_000038_B {
    public static int contaVogais2(String s_FRpJsY) {
        int c_RnPPfO = 0;
        for (int i = 0; i < s_FRpJsY.length(); i++) {
            char c_ZCUKQO = Character.toLowerCase(s_FRpJsY.charAt(i));
            if (c_ZCUKQO=='a'||c_ZCUKQO=='e'||c_ZCUKQO=='i'||c_ZCUKQO=='o'||c_ZCUKQO=='u') c_RnPPfO++;
        }
        return c_RnPPfO;
    }
}
