public class T2_count_vowels_000630_B {
    public static int contaVogais2(String s_KLtstR) {
        int c_cvEVOo = 0;
        for (int i = 0; i < s_KLtstR.length(); i++) {
            char c_beAcYG = Character.toLowerCase(s_KLtstR.charAt(i));
            if (c_beAcYG=='a'||c_beAcYG=='e'||c_beAcYG=='i'||c_beAcYG=='o'||c_beAcYG=='u') c_cvEVOo++;
        }
        return c_cvEVOo;
    }
}
