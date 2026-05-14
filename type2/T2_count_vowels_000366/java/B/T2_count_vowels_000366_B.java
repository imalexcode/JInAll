public class T2_count_vowels_000366_B {
    public static int contaVogais(String s_FSykhw) {
        int c_NVImff = 0;
        for (int i = 0; i < s_FSykhw.length(); i++) {
            char c_OKXjji = Character.toLowerCase(s_FSykhw.charAt(i));
            if (c_OKXjji=='a'||c_OKXjji=='e'||c_OKXjji=='i'||c_OKXjji=='o'||c_OKXjji=='u') c_NVImff++;
        }
        return c_NVImff;
    }
}
