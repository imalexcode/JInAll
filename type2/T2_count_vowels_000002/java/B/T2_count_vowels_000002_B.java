public class T2_count_vowels_000002_B {
    public static int contaVogais2(String s_AAORgy) {
        int c_teWKDO = 0;
        for (int i = 0; i < s_AAORgy.length(); i++) {
            char c_UhIzmS = Character.toLowerCase(s_AAORgy.charAt(i));
            if (c_UhIzmS=='a'||c_UhIzmS=='e'||c_UhIzmS=='i'||c_UhIzmS=='o'||c_UhIzmS=='u') c_teWKDO++;
        }
        return c_teWKDO;
    }
}
