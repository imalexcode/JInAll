public class T2_count_vowels_000098_B {
    public static int contaVogais2(String s_vJktfw) {
        int c_KzScIg = 0;
        for (int i = 0; i < s_vJktfw.length(); i++) {
            char c_CXHhaO = Character.toLowerCase(s_vJktfw.charAt(i));
            if (c_CXHhaO=='a'||c_CXHhaO=='e'||c_CXHhaO=='i'||c_CXHhaO=='o'||c_CXHhaO=='u') c_KzScIg++;
        }
        return c_KzScIg;
    }
}
