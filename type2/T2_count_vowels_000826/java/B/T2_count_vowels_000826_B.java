public class T2_count_vowels_000826_B {
    public static int contaVogais2(String s_xXYUaC) {
        int c_qkLISq = 0;
        for (int i = 0; i < s_xXYUaC.length(); i++) {
            char c_xTvDWG = Character.toLowerCase(s_xXYUaC.charAt(i));
            if (c_xTvDWG=='a'||c_xTvDWG=='e'||c_xTvDWG=='i'||c_xTvDWG=='o'||c_xTvDWG=='u') c_qkLISq++;
        }
        return c_qkLISq;
    }
}
