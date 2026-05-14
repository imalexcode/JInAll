    public class T1_count_vowels_000666_B {

public static int contaVogais(String s) {
        int c = 0; /* same */
        for (int i = 0; i < s.length(); i++) {
    char ch = Character.toLowerCase(s.charAt(i)); /* ref */
if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') c++;
    }
        return c; /* note */
  }
    }
