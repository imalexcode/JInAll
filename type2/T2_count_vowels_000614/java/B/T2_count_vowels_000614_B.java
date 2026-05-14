public class T2_count_vowels_000614_B {
    public static int contaVogais2(String s_kqtMPr) {
        int c_ffcQuT = 0;
        for (int i = 0; i < s_kqtMPr.length(); i++) {
            char c_YBqLhs = Character.toLowerCase(s_kqtMPr.charAt(i));
            if (c_YBqLhs=='a'||c_YBqLhs=='e'||c_YBqLhs=='i'||c_YBqLhs=='o'||c_YBqLhs=='u') c_ffcQuT++;
        }
        return c_ffcQuT;
    }
}
