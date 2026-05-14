public class T2_count_vowels_000314_B {
    public static int contaVogais2(String s_bBkQuo) {
        int c_poWdPp = 0;
        for (int i = 0; i < s_bBkQuo.length(); i++) {
            char c_LsuaNg = Character.toLowerCase(s_bBkQuo.charAt(i));
            if (c_LsuaNg=='a'||c_LsuaNg=='e'||c_LsuaNg=='i'||c_LsuaNg=='o'||c_LsuaNg=='u') c_poWdPp++;
        }
        return c_poWdPp;
    }
}
