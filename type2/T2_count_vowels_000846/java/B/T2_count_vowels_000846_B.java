public class T2_count_vowels_000846_B {
    public static int contaVogais(String s_PqyaAa) {
        int c_mmPyVb = 0;
        for (int i = 0; i < s_PqyaAa.length(); i++) {
            char c_hRRBkh = Character.toLowerCase(s_PqyaAa.charAt(i));
            if (c_hRRBkh=='a'||c_hRRBkh=='e'||c_hRRBkh=='i'||c_hRRBkh=='o'||c_hRRBkh=='u') c_mmPyVb++;
        }
        return c_mmPyVb;
    }
}
