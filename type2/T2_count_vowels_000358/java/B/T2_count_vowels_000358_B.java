public class T2_count_vowels_000358_B {
    public static int contaVogais2(String s_pftrCl) {
        int c_dbkoGM = 0;
        for (int i = 0; i < s_pftrCl.length(); i++) {
            char c_SVIgAc = Character.toLowerCase(s_pftrCl.charAt(i));
            if (c_SVIgAc=='a'||c_SVIgAc=='e'||c_SVIgAc=='i'||c_SVIgAc=='o'||c_SVIgAc=='u') c_dbkoGM++;
        }
        return c_dbkoGM;
    }
}
