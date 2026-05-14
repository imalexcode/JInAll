public class T2_count_vowels_000634_B {
    public static int contaVogais2(String s_pQWchg) {
        int c_tpEzvH = 0;
        for (int i = 0; i < s_pQWchg.length(); i++) {
            char c_zqedpS = Character.toLowerCase(s_pQWchg.charAt(i));
            if (c_zqedpS=='a'||c_zqedpS=='e'||c_zqedpS=='i'||c_zqedpS=='o'||c_zqedpS=='u') c_tpEzvH++;
        }
        return c_tpEzvH;
    }
}
