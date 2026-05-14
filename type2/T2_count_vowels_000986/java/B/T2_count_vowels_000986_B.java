public class T2_count_vowels_000986_B {
    public static int contaVogais2(String s_iGUSNG) {
        int c_IWKzDH = 0;
        for (int i = 0; i < s_iGUSNG.length(); i++) {
            char c_LGskmw = Character.toLowerCase(s_iGUSNG.charAt(i));
            if (c_LGskmw=='a'||c_LGskmw=='e'||c_LGskmw=='i'||c_LGskmw=='o'||c_LGskmw=='u') c_IWKzDH++;
        }
        return c_IWKzDH;
    }
}
