public class T2_count_vowels_000130_B {
    public static int contaVogais2(String s_uamnAQ) {
        int c_QOUnkK = 0;
        for (int i = 0; i < s_uamnAQ.length(); i++) {
            char c_UDNZBQ = Character.toLowerCase(s_uamnAQ.charAt(i));
            if (c_UDNZBQ=='a'||c_UDNZBQ=='e'||c_UDNZBQ=='i'||c_UDNZBQ=='o'||c_UDNZBQ=='u') c_QOUnkK++;
        }
        return c_QOUnkK;
    }
}
