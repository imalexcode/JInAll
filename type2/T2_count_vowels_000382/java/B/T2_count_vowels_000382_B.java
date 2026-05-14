public class T2_count_vowels_000382_B {
    public static int contaVogais2(String s_tHwqZc) {
        int c_KYhyrl = 0;
        for (int i = 0; i < s_tHwqZc.length(); i++) {
            char c_DzblxE = Character.toLowerCase(s_tHwqZc.charAt(i));
            if (c_DzblxE=='a'||c_DzblxE=='e'||c_DzblxE=='i'||c_DzblxE=='o'||c_DzblxE=='u') c_KYhyrl++;
        }
        return c_KYhyrl;
    }
}
