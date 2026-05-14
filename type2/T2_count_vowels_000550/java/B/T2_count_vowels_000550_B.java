public class T2_count_vowels_000550_B {
    public static int contaVogais2(String s_gZOlTa) {
        int c_Xeyahg = 0;
        for (int i = 0; i < s_gZOlTa.length(); i++) {
            char c_qNhrLS = Character.toLowerCase(s_gZOlTa.charAt(i));
            if (c_qNhrLS=='a'||c_qNhrLS=='e'||c_qNhrLS=='i'||c_qNhrLS=='o'||c_qNhrLS=='u') c_Xeyahg++;
        }
        return c_Xeyahg;
    }
}
