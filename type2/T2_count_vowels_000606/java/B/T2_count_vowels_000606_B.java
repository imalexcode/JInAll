public class T2_count_vowels_000606_B {
    public static int contaVogais2(String s_mZsUBH) {
        int c_yGGljr = 0;
        for (int i = 0; i < s_mZsUBH.length(); i++) {
            char c_YHQtvm = Character.toLowerCase(s_mZsUBH.charAt(i));
            if (c_YHQtvm=='a'||c_YHQtvm=='e'||c_YHQtvm=='i'||c_YHQtvm=='o'||c_YHQtvm=='u') c_yGGljr++;
        }
        return c_yGGljr;
    }
}
