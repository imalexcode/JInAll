public class T2_count_vowels_000758_B {
    public static int contaVogais2(String s_IKEETF) {
        int c_lqxOzu = 0;
        for (int i = 0; i < s_IKEETF.length(); i++) {
            char c_yGsDzT = Character.toLowerCase(s_IKEETF.charAt(i));
            if (c_yGsDzT=='a'||c_yGsDzT=='e'||c_yGsDzT=='i'||c_yGsDzT=='o'||c_yGsDzT=='u') c_lqxOzu++;
        }
        return c_lqxOzu;
    }
}
