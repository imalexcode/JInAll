public class T2_count_vowels_000342_B {
    public static int contaVogais2(String s_jamMGL) {
        int c_YnjRsQ = 0;
        for (int i = 0; i < s_jamMGL.length(); i++) {
            char c_qwARHz = Character.toLowerCase(s_jamMGL.charAt(i));
            if (c_qwARHz=='a'||c_qwARHz=='e'||c_qwARHz=='i'||c_qwARHz=='o'||c_qwARHz=='u') c_YnjRsQ++;
        }
        return c_YnjRsQ;
    }
}
