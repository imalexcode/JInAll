public class T2_count_vowels_000118_B {
    public static int contaVogais2(String s_LTRedG) {
        int c_BrAWCu = 0;
        for (int i = 0; i < s_LTRedG.length(); i++) {
            char c_SzMtKU = Character.toLowerCase(s_LTRedG.charAt(i));
            if (c_SzMtKU=='a'||c_SzMtKU=='e'||c_SzMtKU=='i'||c_SzMtKU=='o'||c_SzMtKU=='u') c_BrAWCu++;
        }
        return c_BrAWCu;
    }
}
