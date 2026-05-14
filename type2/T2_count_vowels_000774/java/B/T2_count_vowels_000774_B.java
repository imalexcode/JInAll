public class T2_count_vowels_000774_B {
    public static int contaVogais2(String s_qaRYTw) {
        int c_kXWPac = 0;
        for (int i = 0; i < s_qaRYTw.length(); i++) {
            char c_OKeoOM = Character.toLowerCase(s_qaRYTw.charAt(i));
            if (c_OKeoOM=='a'||c_OKeoOM=='e'||c_OKeoOM=='i'||c_OKeoOM=='o'||c_OKeoOM=='u') c_kXWPac++;
        }
        return c_kXWPac;
    }
}
