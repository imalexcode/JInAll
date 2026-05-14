public class T2_count_vowels_000174_B {
    public static int contaVogais(String s_dMzyII) {
        int c_qRMqof = 0;
        for (int i = 0; i < s_dMzyII.length(); i++) {
            char c_EGzmNl = Character.toLowerCase(s_dMzyII.charAt(i));
            if (c_EGzmNl=='a'||c_EGzmNl=='e'||c_EGzmNl=='i'||c_EGzmNl=='o'||c_EGzmNl=='u') c_qRMqof++;
        }
        return c_qRMqof;
    }
}
