public class T2_count_vowels_000218_B {
    public static int contaVogais2(String s_rtaDXs) {
        int c_pmPguq = 0;
        for (int i = 0; i < s_rtaDXs.length(); i++) {
            char c_XajcvX = Character.toLowerCase(s_rtaDXs.charAt(i));
            if (c_XajcvX=='a'||c_XajcvX=='e'||c_XajcvX=='i'||c_XajcvX=='o'||c_XajcvX=='u') c_pmPguq++;
        }
        return c_pmPguq;
    }
}
