public class T2_count_vowels_000390_B {
    public static int contaVogais2(String s_mXIzcR) {
        int c_RjGbhN = 0;
        for (int i = 0; i < s_mXIzcR.length(); i++) {
            char c_ApglMa = Character.toLowerCase(s_mXIzcR.charAt(i));
            if (c_ApglMa=='a'||c_ApglMa=='e'||c_ApglMa=='i'||c_ApglMa=='o'||c_ApglMa=='u') c_RjGbhN++;
        }
        return c_RjGbhN;
    }
}
