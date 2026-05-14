public class T2_count_vowels_000230_B {
    public static int contaVogais2(String s_drIgwa) {
        int c_ykEVCN = 0;
        for (int i = 0; i < s_drIgwa.length(); i++) {
            char c_ZcRmsQ = Character.toLowerCase(s_drIgwa.charAt(i));
            if (c_ZcRmsQ=='a'||c_ZcRmsQ=='e'||c_ZcRmsQ=='i'||c_ZcRmsQ=='o'||c_ZcRmsQ=='u') c_ykEVCN++;
        }
        return c_ykEVCN;
    }
}
