public class T2_count_vowels_000222_B {
    public static int contaVogais2(String s_DsWXyR) {
        int c_wcRTif = 0;
        for (int i = 0; i < s_DsWXyR.length(); i++) {
            char c_TbXAXs = Character.toLowerCase(s_DsWXyR.charAt(i));
            if (c_TbXAXs=='a'||c_TbXAXs=='e'||c_TbXAXs=='i'||c_TbXAXs=='o'||c_TbXAXs=='u') c_wcRTif++;
        }
        return c_wcRTif;
    }
}
