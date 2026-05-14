public class T2_count_vowels_000690_B {
    public static int contaVogais(String s_XGjmKe) {
        int c_JwdRPH = 0;
        for (int i = 0; i < s_XGjmKe.length(); i++) {
            char c_sYghsw = Character.toLowerCase(s_XGjmKe.charAt(i));
            if (c_sYghsw=='a'||c_sYghsw=='e'||c_sYghsw=='i'||c_sYghsw=='o'||c_sYghsw=='u') c_JwdRPH++;
        }
        return c_JwdRPH;
    }
}
