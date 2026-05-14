public class T2_count_vowels_000322_B {
    public static int contaVogais2(String s_coExur) {
        int c_BbKAXo = 0;
        for (int i = 0; i < s_coExur.length(); i++) {
            char c_JMViqo = Character.toLowerCase(s_coExur.charAt(i));
            if (c_JMViqo=='a'||c_JMViqo=='e'||c_JMViqo=='i'||c_JMViqo=='o'||c_JMViqo=='u') c_BbKAXo++;
        }
        return c_BbKAXo;
    }
}
