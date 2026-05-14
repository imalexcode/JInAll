public class T2_count_vowels_000926_B {
    public static int contaVogais2(String s_YnMweD) {
        int c_LlWuGU = 0;
        for (int i = 0; i < s_YnMweD.length(); i++) {
            char c_KpDkYT = Character.toLowerCase(s_YnMweD.charAt(i));
            if (c_KpDkYT=='a'||c_KpDkYT=='e'||c_KpDkYT=='i'||c_KpDkYT=='o'||c_KpDkYT=='u') c_LlWuGU++;
        }
        return c_LlWuGU;
    }
}
