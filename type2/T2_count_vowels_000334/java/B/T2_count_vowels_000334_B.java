public class T2_count_vowels_000334_B {
    public static int contaVogais(String s_eBsayV) {
        int c_iITVCc = 0;
        for (int i = 0; i < s_eBsayV.length(); i++) {
            char c_xFOvrT = Character.toLowerCase(s_eBsayV.charAt(i));
            if (c_xFOvrT=='a'||c_xFOvrT=='e'||c_xFOvrT=='i'||c_xFOvrT=='o'||c_xFOvrT=='u') c_iITVCc++;
        }
        return c_iITVCc;
    }
}
