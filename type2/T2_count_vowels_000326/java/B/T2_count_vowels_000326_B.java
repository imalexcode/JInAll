public class T2_count_vowels_000326_B {
    public static int contaVogais2(String s_eJMAeo) {
        int c_bClduO = 0;
        for (int i = 0; i < s_eJMAeo.length(); i++) {
            char c_NghdVj = Character.toLowerCase(s_eJMAeo.charAt(i));
            if (c_NghdVj=='a'||c_NghdVj=='e'||c_NghdVj=='i'||c_NghdVj=='o'||c_NghdVj=='u') c_bClduO++;
        }
        return c_bClduO;
    }
}
