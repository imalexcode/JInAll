public class T2_count_vowels_000078_B {
    public static int contaVogais2(String s_uMWHCA) {
        int c_GvXLEL = 0;
        for (int i = 0; i < s_uMWHCA.length(); i++) {
            char c_hUOKii = Character.toLowerCase(s_uMWHCA.charAt(i));
            if (c_hUOKii=='a'||c_hUOKii=='e'||c_hUOKii=='i'||c_hUOKii=='o'||c_hUOKii=='u') c_GvXLEL++;
        }
        return c_GvXLEL;
    }
}
