public class T2_count_vowels_000478_B {
    public static int contaVogais2(String s_ZuseGI) {
        int c_WdZMKD = 0;
        for (int i = 0; i < s_ZuseGI.length(); i++) {
            char c_qBVXIh = Character.toLowerCase(s_ZuseGI.charAt(i));
            if (c_qBVXIh=='a'||c_qBVXIh=='e'||c_qBVXIh=='i'||c_qBVXIh=='o'||c_qBVXIh=='u') c_WdZMKD++;
        }
        return c_WdZMKD;
    }
}
