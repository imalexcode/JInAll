public class T2_count_vowels_000494_B {
    public static int contaVogais2(String s_MTTiIG) {
        int c_IOGKoL = 0;
        for (int i = 0; i < s_MTTiIG.length(); i++) {
            char c_xfinrg = Character.toLowerCase(s_MTTiIG.charAt(i));
            if (c_xfinrg=='a'||c_xfinrg=='e'||c_xfinrg=='i'||c_xfinrg=='o'||c_xfinrg=='u') c_IOGKoL++;
        }
        return c_IOGKoL;
    }
}
