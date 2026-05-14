public class T2_count_vowels_000666_B {
    public static int contaVogais2(String s_AucQeV) {
        int c_lEfAgA = 0;
        for (int i = 0; i < s_AucQeV.length(); i++) {
            char c_JfxMWj = Character.toLowerCase(s_AucQeV.charAt(i));
            if (c_JfxMWj=='a'||c_JfxMWj=='e'||c_JfxMWj=='i'||c_JfxMWj=='o'||c_JfxMWj=='u') c_lEfAgA++;
        }
        return c_lEfAgA;
    }
}
