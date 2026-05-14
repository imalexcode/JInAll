public class T2_count_vowels_000122_B {
    public static int contaVogais2(String s_lzcNlH) {
        int c_JjaaDq = 0;
        for (int i = 0; i < s_lzcNlH.length(); i++) {
            char c_OhWvCn = Character.toLowerCase(s_lzcNlH.charAt(i));
            if (c_OhWvCn=='a'||c_OhWvCn=='e'||c_OhWvCn=='i'||c_OhWvCn=='o'||c_OhWvCn=='u') c_JjaaDq++;
        }
        return c_JjaaDq;
    }
}
