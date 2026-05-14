public class T2_count_vowels_000110_B {
    public static int contaVogais2(String s_cpzdCj) {
        int c_pyWCwu = 0;
        for (int i = 0; i < s_cpzdCj.length(); i++) {
            char c_rRqUrI = Character.toLowerCase(s_cpzdCj.charAt(i));
            if (c_rRqUrI=='a'||c_rRqUrI=='e'||c_rRqUrI=='i'||c_rRqUrI=='o'||c_rRqUrI=='u') c_pyWCwu++;
        }
        return c_pyWCwu;
    }
}
