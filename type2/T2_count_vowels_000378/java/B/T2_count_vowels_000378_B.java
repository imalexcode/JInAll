public class T2_count_vowels_000378_B {
    public static int contaVogais2(String s_bhKwsT) {
        int c_OgJHLq = 0;
        for (int i = 0; i < s_bhKwsT.length(); i++) {
            char c_ItfuxU = Character.toLowerCase(s_bhKwsT.charAt(i));
            if (c_ItfuxU=='a'||c_ItfuxU=='e'||c_ItfuxU=='i'||c_ItfuxU=='o'||c_ItfuxU=='u') c_OgJHLq++;
        }
        return c_OgJHLq;
    }
}
