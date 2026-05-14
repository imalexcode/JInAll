public class T2_count_vowels_000642_B {
    public static int contaVogais2(String s_koPkls) {
        int c_vstAJr = 0;
        for (int i = 0; i < s_koPkls.length(); i++) {
            char c_MtpRQZ = Character.toLowerCase(s_koPkls.charAt(i));
            if (c_MtpRQZ=='a'||c_MtpRQZ=='e'||c_MtpRQZ=='i'||c_MtpRQZ=='o'||c_MtpRQZ=='u') c_vstAJr++;
        }
        return c_vstAJr;
    }
}
