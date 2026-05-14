public class T2_count_vowels_000018_B {
    public static int contaVogais2(String s_qDRvVM) {
        int c_hZjFmt = 0;
        for (int i = 0; i < s_qDRvVM.length(); i++) {
            char c_QbprKH = Character.toLowerCase(s_qDRvVM.charAt(i));
            if (c_QbprKH=='a'||c_QbprKH=='e'||c_QbprKH=='i'||c_QbprKH=='o'||c_QbprKH=='u') c_hZjFmt++;
        }
        return c_hZjFmt;
    }
}
