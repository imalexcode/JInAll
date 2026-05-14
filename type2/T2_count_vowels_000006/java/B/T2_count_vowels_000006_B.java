public class T2_count_vowels_000006_B {
    public static int contaVogais2(String s_HgQQvl) {
        int c_VuLBBK = 0;
        for (int i = 0; i < s_HgQQvl.length(); i++) {
            char c_kMvjZU = Character.toLowerCase(s_HgQQvl.charAt(i));
            if (c_kMvjZU=='a'||c_kMvjZU=='e'||c_kMvjZU=='i'||c_kMvjZU=='o'||c_kMvjZU=='u') c_VuLBBK++;
        }
        return c_VuLBBK;
    }
}
