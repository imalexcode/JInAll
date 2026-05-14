public class T2_count_vowels_000014_B {
    public static int contaVogais2(String s_rXWGyg) {
        int c_GEhrmz = 0;
        for (int i = 0; i < s_rXWGyg.length(); i++) {
            char c_CwmUZM = Character.toLowerCase(s_rXWGyg.charAt(i));
            if (c_CwmUZM=='a'||c_CwmUZM=='e'||c_CwmUZM=='i'||c_CwmUZM=='o'||c_CwmUZM=='u') c_GEhrmz++;
        }
        return c_GEhrmz;
    }
}
