public class T2_count_vowels_000862_B {
    public static int contaVogais2(String s_JPhajD) {
        int c_vTVtAB = 0;
        for (int i = 0; i < s_JPhajD.length(); i++) {
            char c_ExkPvA = Character.toLowerCase(s_JPhajD.charAt(i));
            if (c_ExkPvA=='a'||c_ExkPvA=='e'||c_ExkPvA=='i'||c_ExkPvA=='o'||c_ExkPvA=='u') c_vTVtAB++;
        }
        return c_vTVtAB;
    }
}
