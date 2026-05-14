public class T2_count_vowels_000830_B {
    public static int contaVogais2(String s_hipiWW) {
        int c_DSmOBC = 0;
        for (int i = 0; i < s_hipiWW.length(); i++) {
            char c_awMPZU = Character.toLowerCase(s_hipiWW.charAt(i));
            if (c_awMPZU=='a'||c_awMPZU=='e'||c_awMPZU=='i'||c_awMPZU=='o'||c_awMPZU=='u') c_DSmOBC++;
        }
        return c_DSmOBC;
    }
}
