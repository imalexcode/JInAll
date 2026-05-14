public class T2_count_vowels_000302_B {
    public static int contaVogais2(String s_UcizXS) {
        int c_yrXvXD = 0;
        for (int i = 0; i < s_UcizXS.length(); i++) {
            char c_EoLlIm = Character.toLowerCase(s_UcizXS.charAt(i));
            if (c_EoLlIm=='a'||c_EoLlIm=='e'||c_EoLlIm=='i'||c_EoLlIm=='o'||c_EoLlIm=='u') c_yrXvXD++;
        }
        return c_yrXvXD;
    }
}
