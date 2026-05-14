public class T2_count_vowels_000982_B {
    public static int contaVogais(String s_ehGZba) {
        int c_BcTtTW = 0;
        for (int i = 0; i < s_ehGZba.length(); i++) {
            char c_WIHutY = Character.toLowerCase(s_ehGZba.charAt(i));
            if (c_WIHutY=='a'||c_WIHutY=='e'||c_WIHutY=='i'||c_WIHutY=='o'||c_WIHutY=='u') c_BcTtTW++;
        }
        return c_BcTtTW;
    }
}
