public class T2_count_vowels_000362_B {
    public static int contaVogais2(String s_plnBUi) {
        int c_FJCycF = 0;
        for (int i = 0; i < s_plnBUi.length(); i++) {
            char c_uhyxJb = Character.toLowerCase(s_plnBUi.charAt(i));
            if (c_uhyxJb=='a'||c_uhyxJb=='e'||c_uhyxJb=='i'||c_uhyxJb=='o'||c_uhyxJb=='u') c_FJCycF++;
        }
        return c_FJCycF;
    }
}
