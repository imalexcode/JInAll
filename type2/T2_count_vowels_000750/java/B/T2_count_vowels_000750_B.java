public class T2_count_vowels_000750_B {
    public static int contaVogais2(String s_cRAoss) {
        int c_vFXpvI = 0;
        for (int i = 0; i < s_cRAoss.length(); i++) {
            char c_hWlIqM = Character.toLowerCase(s_cRAoss.charAt(i));
            if (c_hWlIqM=='a'||c_hWlIqM=='e'||c_hWlIqM=='i'||c_hWlIqM=='o'||c_hWlIqM=='u') c_vFXpvI++;
        }
        return c_vFXpvI;
    }
}
