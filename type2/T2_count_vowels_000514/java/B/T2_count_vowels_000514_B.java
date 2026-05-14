public class T2_count_vowels_000514_B {
    public static int contaVogais2(String s_ftFbbP) {
        int c_bbdIrl = 0;
        for (int i = 0; i < s_ftFbbP.length(); i++) {
            char c_LmirWg = Character.toLowerCase(s_ftFbbP.charAt(i));
            if (c_LmirWg=='a'||c_LmirWg=='e'||c_LmirWg=='i'||c_LmirWg=='o'||c_LmirWg=='u') c_bbdIrl++;
        }
        return c_bbdIrl;
    }
}
