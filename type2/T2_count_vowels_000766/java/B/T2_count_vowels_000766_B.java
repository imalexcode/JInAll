public class T2_count_vowels_000766_B {
    public static int contaVogais(String s_zwoLAF) {
        int c_fiIsPJ = 0;
        for (int i = 0; i < s_zwoLAF.length(); i++) {
            char c_kXMCPV = Character.toLowerCase(s_zwoLAF.charAt(i));
            if (c_kXMCPV=='a'||c_kXMCPV=='e'||c_kXMCPV=='i'||c_kXMCPV=='o'||c_kXMCPV=='u') c_fiIsPJ++;
        }
        return c_fiIsPJ;
    }
}
