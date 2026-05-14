public class T2_count_vowels_000138_B {
    public static int contaVogais2(String s_sVLBVG) {
        int c_ZlhofK = 0;
        for (int i = 0; i < s_sVLBVG.length(); i++) {
            char c_CvxVqR = Character.toLowerCase(s_sVLBVG.charAt(i));
            if (c_CvxVqR=='a'||c_CvxVqR=='e'||c_CvxVqR=='i'||c_CvxVqR=='o'||c_CvxVqR=='u') c_ZlhofK++;
        }
        return c_ZlhofK;
    }
}
