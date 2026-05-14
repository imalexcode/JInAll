public class T2_count_vowels_000126_B {
    public static int contaVogais2(String s_myjfSG) {
        int c_ihmnjp = 0;
        for (int i = 0; i < s_myjfSG.length(); i++) {
            char c_pzYoYc = Character.toLowerCase(s_myjfSG.charAt(i));
            if (c_pzYoYc=='a'||c_pzYoYc=='e'||c_pzYoYc=='i'||c_pzYoYc=='o'||c_pzYoYc=='u') c_ihmnjp++;
        }
        return c_ihmnjp;
    }
}
