public class T4_count_vowels_000650_B {
    public static int contaVogais(String s) {
        if (s == null || s.isEmpty()) return 0;
        String vs = "aeiou";
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (vs.indexOf(ch) >= 0) c++;
        }
        return c;
    }
}
