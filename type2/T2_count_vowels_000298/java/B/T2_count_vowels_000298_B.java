public class T2_count_vowels_000298_B {
    public static int contaVogais2(String s_XByqRX) {
        int c_lWOsYn = 0;
        for (int i = 0; i < s_XByqRX.length(); i++) {
            char c_cwOoXD = Character.toLowerCase(s_XByqRX.charAt(i));
            if (c_cwOoXD=='a'||c_cwOoXD=='e'||c_cwOoXD=='i'||c_cwOoXD=='o'||c_cwOoXD=='u') c_lWOsYn++;
        }
        return c_lWOsYn;
    }
}
