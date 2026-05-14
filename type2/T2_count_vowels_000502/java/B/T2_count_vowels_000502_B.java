public class T2_count_vowels_000502_B {
    public static int contaVogais2(String s_YWkZBr) {
        int c_haDkDJ = 0;
        for (int i = 0; i < s_YWkZBr.length(); i++) {
            char c_UkJoQz = Character.toLowerCase(s_YWkZBr.charAt(i));
            if (c_UkJoQz=='a'||c_UkJoQz=='e'||c_UkJoQz=='i'||c_UkJoQz=='o'||c_UkJoQz=='u') c_haDkDJ++;
        }
        return c_haDkDJ;
    }
}
