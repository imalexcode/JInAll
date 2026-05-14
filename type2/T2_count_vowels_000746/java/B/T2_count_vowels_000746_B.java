public class T2_count_vowels_000746_B {
    public static int contaVogais(String s_zHApuk) {
        int c_NHncRx = 0;
        for (int i = 0; i < s_zHApuk.length(); i++) {
            char c_YYdoBg = Character.toLowerCase(s_zHApuk.charAt(i));
            if (c_YYdoBg=='a'||c_YYdoBg=='e'||c_YYdoBg=='i'||c_YYdoBg=='o'||c_YYdoBg=='u') c_NHncRx++;
        }
        return c_NHncRx;
    }
}
