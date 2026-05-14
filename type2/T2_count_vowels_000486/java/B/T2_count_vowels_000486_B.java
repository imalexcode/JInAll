public class T2_count_vowels_000486_B {
    public static int contaVogais2(String s_DaTYkC) {
        int c_OgnWNW = 0;
        for (int i = 0; i < s_DaTYkC.length(); i++) {
            char c_IqmgwB = Character.toLowerCase(s_DaTYkC.charAt(i));
            if (c_IqmgwB=='a'||c_IqmgwB=='e'||c_IqmgwB=='i'||c_IqmgwB=='o'||c_IqmgwB=='u') c_OgnWNW++;
        }
        return c_OgnWNW;
    }
}
