public class T2_count_vowels_000206_B {
    public static int contaVogais2(String s_bpHCqy) {
        int c_XDqTqj = 0;
        for (int i = 0; i < s_bpHCqy.length(); i++) {
            char c_nYOGQJ = Character.toLowerCase(s_bpHCqy.charAt(i));
            if (c_nYOGQJ=='a'||c_nYOGQJ=='e'||c_nYOGQJ=='i'||c_nYOGQJ=='o'||c_nYOGQJ=='u') c_XDqTqj++;
        }
        return c_XDqTqj;
    }
}
