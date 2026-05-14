public class T2_count_vowels_000186_B {
    public static int contaVogais2(String s_KUmKVC) {
        int c_yMwJxF = 0;
        for (int i = 0; i < s_KUmKVC.length(); i++) {
            char c_avYxIP = Character.toLowerCase(s_KUmKVC.charAt(i));
            if (c_avYxIP=='a'||c_avYxIP=='e'||c_avYxIP=='i'||c_avYxIP=='o'||c_avYxIP=='u') c_yMwJxF++;
        }
        return c_yMwJxF;
    }
}
