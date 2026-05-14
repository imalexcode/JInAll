public class T2_count_vowels_000210_B {
    public static int contaVogais2(String s_qMsNFv) {
        int c_QLewaW = 0;
        for (int i = 0; i < s_qMsNFv.length(); i++) {
            char c_aPGiwG = Character.toLowerCase(s_qMsNFv.charAt(i));
            if (c_aPGiwG=='a'||c_aPGiwG=='e'||c_aPGiwG=='i'||c_aPGiwG=='o'||c_aPGiwG=='u') c_QLewaW++;
        }
        return c_QLewaW;
    }
}
