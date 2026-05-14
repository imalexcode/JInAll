public class T2_count_vowels_000318_B {
    public static int contaVogais2(String s_IkbTYm) {
        int c_XDWTWa = 0;
        for (int i = 0; i < s_IkbTYm.length(); i++) {
            char c_qWjRda = Character.toLowerCase(s_IkbTYm.charAt(i));
            if (c_qWjRda=='a'||c_qWjRda=='e'||c_qWjRda=='i'||c_qWjRda=='o'||c_qWjRda=='u') c_XDWTWa++;
        }
        return c_XDWTWa;
    }
}
