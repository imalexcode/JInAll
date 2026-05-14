public class T2_count_vowels_000678_B {
    public static int contaVogais2(String s_HQqjzq) {
        int c_mwIEmp = 0;
        for (int i = 0; i < s_HQqjzq.length(); i++) {
            char c_faOYIH = Character.toLowerCase(s_HQqjzq.charAt(i));
            if (c_faOYIH=='a'||c_faOYIH=='e'||c_faOYIH=='i'||c_faOYIH=='o'||c_faOYIH=='u') c_mwIEmp++;
        }
        return c_mwIEmp;
    }
}
