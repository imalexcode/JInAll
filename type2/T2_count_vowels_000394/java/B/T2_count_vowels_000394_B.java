public class T2_count_vowels_000394_B {
    public static int contaVogais2(String s_thvMnC) {
        int c_hfWcDJ = 0;
        for (int i = 0; i < s_thvMnC.length(); i++) {
            char c_VBBTuw = Character.toLowerCase(s_thvMnC.charAt(i));
            if (c_VBBTuw=='a'||c_VBBTuw=='e'||c_VBBTuw=='i'||c_VBBTuw=='o'||c_VBBTuw=='u') c_hfWcDJ++;
        }
        return c_hfWcDJ;
    }
}
