public class T2_count_vowels_000954_B {
    public static int contaVogais(String s_tZYxLH) {
        int c_hnjZKP = 0;
        for (int i = 0; i < s_tZYxLH.length(); i++) {
            char c_jCxGBm = Character.toLowerCase(s_tZYxLH.charAt(i));
            if (c_jCxGBm=='a'||c_jCxGBm=='e'||c_jCxGBm=='i'||c_jCxGBm=='o'||c_jCxGBm=='u') c_hnjZKP++;
        }
        return c_hnjZKP;
    }
}
