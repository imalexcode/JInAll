public class T2_count_vowels_000170_B {
    public static int contaVogais2(String s_soMkkW) {
        int c_RXxXFY = 0;
        for (int i = 0; i < s_soMkkW.length(); i++) {
            char c_bDZviz = Character.toLowerCase(s_soMkkW.charAt(i));
            if (c_bDZviz=='a'||c_bDZviz=='e'||c_bDZviz=='i'||c_bDZviz=='o'||c_bDZviz=='u') c_RXxXFY++;
        }
        return c_RXxXFY;
    }
}
