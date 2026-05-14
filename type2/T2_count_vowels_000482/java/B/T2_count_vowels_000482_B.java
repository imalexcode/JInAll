public class T2_count_vowels_000482_B {
    public static int contaVogais2(String s_qxfNeT) {
        int c_flhoge = 0;
        for (int i = 0; i < s_qxfNeT.length(); i++) {
            char c_NMTYic = Character.toLowerCase(s_qxfNeT.charAt(i));
            if (c_NMTYic=='a'||c_NMTYic=='e'||c_NMTYic=='i'||c_NMTYic=='o'||c_NMTYic=='u') c_flhoge++;
        }
        return c_flhoge;
    }
}
