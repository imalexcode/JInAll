public class T2_count_vowels_000662_B {
    public static int contaVogais2(String s_idzzTg) {
        int c_neflDG = 0;
        for (int i = 0; i < s_idzzTg.length(); i++) {
            char c_CFsvkG = Character.toLowerCase(s_idzzTg.charAt(i));
            if (c_CFsvkG=='a'||c_CFsvkG=='e'||c_CFsvkG=='i'||c_CFsvkG=='o'||c_CFsvkG=='u') c_neflDG++;
        }
        return c_neflDG;
    }
}
