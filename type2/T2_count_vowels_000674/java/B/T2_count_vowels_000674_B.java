public class T2_count_vowels_000674_B {
    public static int contaVogais2(String s_TRgPLI) {
        int c_KzhnCb = 0;
        for (int i = 0; i < s_TRgPLI.length(); i++) {
            char c_sesUwH = Character.toLowerCase(s_TRgPLI.charAt(i));
            if (c_sesUwH=='a'||c_sesUwH=='e'||c_sesUwH=='i'||c_sesUwH=='o'||c_sesUwH=='u') c_KzhnCb++;
        }
        return c_KzhnCb;
    }
}
