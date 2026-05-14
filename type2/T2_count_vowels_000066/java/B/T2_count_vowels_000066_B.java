public class T2_count_vowels_000066_B {
    public static int contaVogais2(String s_IjRAQP) {
        int c_hZicFw = 0;
        for (int i = 0; i < s_IjRAQP.length(); i++) {
            char c_NWAmpd = Character.toLowerCase(s_IjRAQP.charAt(i));
            if (c_NWAmpd=='a'||c_NWAmpd=='e'||c_NWAmpd=='i'||c_NWAmpd=='o'||c_NWAmpd=='u') c_hZicFw++;
        }
        return c_hZicFw;
    }
}
