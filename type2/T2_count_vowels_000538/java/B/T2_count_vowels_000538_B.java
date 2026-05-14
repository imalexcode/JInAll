public class T2_count_vowels_000538_B {
    public static int contaVogais2(String s_QxiSIU) {
        int c_YnaXcL = 0;
        for (int i = 0; i < s_QxiSIU.length(); i++) {
            char c_bFEjNL = Character.toLowerCase(s_QxiSIU.charAt(i));
            if (c_bFEjNL=='a'||c_bFEjNL=='e'||c_bFEjNL=='i'||c_bFEjNL=='o'||c_bFEjNL=='u') c_YnaXcL++;
        }
        return c_YnaXcL;
    }
}
