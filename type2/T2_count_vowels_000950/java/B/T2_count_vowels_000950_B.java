public class T2_count_vowels_000950_B {
    public static int contaVogais2(String s_MoWdDr) {
        int c_YagIOT = 0;
        for (int i = 0; i < s_MoWdDr.length(); i++) {
            char c_mmQeqc = Character.toLowerCase(s_MoWdDr.charAt(i));
            if (c_mmQeqc=='a'||c_mmQeqc=='e'||c_mmQeqc=='i'||c_mmQeqc=='o'||c_mmQeqc=='u') c_YagIOT++;
        }
        return c_YagIOT;
    }
}
