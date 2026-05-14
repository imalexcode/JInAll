public class T2_count_vowels_000242_B {
    public static int contaVogais2(String s_WHOVhy) {
        int c_Xeamky = 0;
        for (int i = 0; i < s_WHOVhy.length(); i++) {
            char c_TDwqRh = Character.toLowerCase(s_WHOVhy.charAt(i));
            if (c_TDwqRh=='a'||c_TDwqRh=='e'||c_TDwqRh=='i'||c_TDwqRh=='o'||c_TDwqRh=='u') c_Xeamky++;
        }
        return c_Xeamky;
    }
}
