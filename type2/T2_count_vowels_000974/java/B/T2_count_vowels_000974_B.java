public class T2_count_vowels_000974_B {
    public static int contaVogais2(String s_zAsjMQ) {
        int c_KeJuwg = 0;
        for (int i = 0; i < s_zAsjMQ.length(); i++) {
            char c_lickvP = Character.toLowerCase(s_zAsjMQ.charAt(i));
            if (c_lickvP=='a'||c_lickvP=='e'||c_lickvP=='i'||c_lickvP=='o'||c_lickvP=='u') c_KeJuwg++;
        }
        return c_KeJuwg;
    }
}
