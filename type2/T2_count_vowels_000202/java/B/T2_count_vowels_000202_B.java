public class T2_count_vowels_000202_B {
    public static int contaVogais2(String s_FkFgyX) {
        int c_WPtvdc = 0;
        for (int i = 0; i < s_FkFgyX.length(); i++) {
            char c_WtpnmN = Character.toLowerCase(s_FkFgyX.charAt(i));
            if (c_WtpnmN=='a'||c_WtpnmN=='e'||c_WtpnmN=='i'||c_WtpnmN=='o'||c_WtpnmN=='u') c_WPtvdc++;
        }
        return c_WPtvdc;
    }
}
