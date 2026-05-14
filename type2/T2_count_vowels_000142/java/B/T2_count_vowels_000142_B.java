public class T2_count_vowels_000142_B {
    public static int contaVogais2(String s_ATOqkR) {
        int c_dzOyZY = 0;
        for (int i = 0; i < s_ATOqkR.length(); i++) {
            char c_NPdWQX = Character.toLowerCase(s_ATOqkR.charAt(i));
            if (c_NPdWQX=='a'||c_NPdWQX=='e'||c_NPdWQX=='i'||c_NPdWQX=='o'||c_NPdWQX=='u') c_dzOyZY++;
        }
        return c_dzOyZY;
    }
}
