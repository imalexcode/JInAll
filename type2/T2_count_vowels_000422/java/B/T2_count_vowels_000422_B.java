public class T2_count_vowels_000422_B {
    public static int contaVogais2(String s_MKjLbi) {
        int c_LrwHSX = 0;
        for (int i = 0; i < s_MKjLbi.length(); i++) {
            char c_DidgFH = Character.toLowerCase(s_MKjLbi.charAt(i));
            if (c_DidgFH=='a'||c_DidgFH=='e'||c_DidgFH=='i'||c_DidgFH=='o'||c_DidgFH=='u') c_LrwHSX++;
        }
        return c_LrwHSX;
    }
}
