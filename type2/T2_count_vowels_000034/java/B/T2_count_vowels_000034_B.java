public class T2_count_vowels_000034_B {
    public static int contaVogais2(String s_ukrzke) {
        int c_ReoVRl = 0;
        for (int i = 0; i < s_ukrzke.length(); i++) {
            char c_mdwadt = Character.toLowerCase(s_ukrzke.charAt(i));
            if (c_mdwadt=='a'||c_mdwadt=='e'||c_mdwadt=='i'||c_mdwadt=='o'||c_mdwadt=='u') c_ReoVRl++;
        }
        return c_ReoVRl;
    }
}
