public class T2_count_vowels_000450_B {
    public static int contaVogais2(String s_DSJDsP) {
        int c_eNQrdx = 0;
        for (int i = 0; i < s_DSJDsP.length(); i++) {
            char c_wqZJfZ = Character.toLowerCase(s_DSJDsP.charAt(i));
            if (c_wqZJfZ=='a'||c_wqZJfZ=='e'||c_wqZJfZ=='i'||c_wqZJfZ=='o'||c_wqZJfZ=='u') c_eNQrdx++;
        }
        return c_eNQrdx;
    }
}
