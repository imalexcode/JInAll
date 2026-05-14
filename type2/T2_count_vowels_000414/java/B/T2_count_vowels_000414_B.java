public class T2_count_vowels_000414_B {
    public static int contaVogais2(String s_auwdHp) {
        int c_VagERt = 0;
        for (int i = 0; i < s_auwdHp.length(); i++) {
            char c_XITEEv = Character.toLowerCase(s_auwdHp.charAt(i));
            if (c_XITEEv=='a'||c_XITEEv=='e'||c_XITEEv=='i'||c_XITEEv=='o'||c_XITEEv=='u') c_VagERt++;
        }
        return c_VagERt;
    }
}
