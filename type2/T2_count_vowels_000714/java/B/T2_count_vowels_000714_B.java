public class T2_count_vowels_000714_B {
    public static int contaVogais2(String s_iJUWAy) {
        int c_ymssFh = 0;
        for (int i = 0; i < s_iJUWAy.length(); i++) {
            char c_xSRvCv = Character.toLowerCase(s_iJUWAy.charAt(i));
            if (c_xSRvCv=='a'||c_xSRvCv=='e'||c_xSRvCv=='i'||c_xSRvCv=='o'||c_xSRvCv=='u') c_ymssFh++;
        }
        return c_ymssFh;
    }
}
