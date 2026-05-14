public class T2_count_vowels_000918_B {
    public static int contaVogais(String s_HnuhNe) {
        int c_EbyKQM = 0;
        for (int i = 0; i < s_HnuhNe.length(); i++) {
            char c_EYXiYs = Character.toLowerCase(s_HnuhNe.charAt(i));
            if (c_EYXiYs=='a'||c_EYXiYs=='e'||c_EYXiYs=='i'||c_EYXiYs=='o'||c_EYXiYs=='u') c_EbyKQM++;
        }
        return c_EbyKQM;
    }
}
