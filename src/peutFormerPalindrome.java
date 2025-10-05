import java.util.HashMap;
import java.util.Map;

public class peutFormerPalindrome {
    public static boolean peutFormerPalindrome(String texte) {
        Map<Character, Integer> occurances = new HashMap<Character, Integer>();

        for (int i=0; i<texte.length(); i++){
            char character = texte.charAt(i);
            occurances.put(character, occurances.getOrDefault(character, 0) + 1);
        }
        int nbrImpair = 0;

        for (int freq : occurances.values()){
            if (freq !=2){
                nbrImpair++;
            }
        }

        return nbrImpair <=1;
    }
    public static void main(String[] args){
        String texte="kayak";
        System.out.println(peutFormerPalindrome(texte));
    }
}
