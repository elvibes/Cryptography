public class VigenereCipher{
    public static void main (String[] args) {
        System.out.println(encode("ATTACK AT DAWN", "LEMON"));
        System.out.println(decode("LXFOPV EF RNHR", "LEMON"));
    }
    
    public static String encode(String plainText, String keyword) {
        //i = (i + 1) % keyword.length(); to make keyword loop and wraparound
        String cipherText = "";
        String nkey = "";

        int base = 97;
        int k = 0;
        int plaini = 0;
        while (plaini < plainText.length()) {
            if (Character.isLetter(plainText.charAt(plaini))) {
                nkey += keyword.substring(k, k+1);
                if (nkey.length() == plainText.length()) {
                    break;
                }
                k = (k + 1) % keyword.length();
                plaini++;
            } else {
                nkey += plainText.substring(plaini, plaini+1);

                if (nkey.length() == plainText.length()) {
                    break;
                }
                plaini++;
            }
        }

        for (int i = 0; i < plainText.length(); i++) {
            if (Character.isLetter(plainText.charAt(i))) {
                //finds the index of keyword letters
                char letter = nkey.charAt(i); //same as substring
                base = 97;
                if (Character.isUpperCase(letter)) {
                    base = 65;
                }
                int keywordn = letter - base; //shifting from unicode to 0-25

                //finds the index of plaintext
                char plainletter = plainText.charAt(i); //same as substring
                base = 97;
                if (Character.isUpperCase(plainletter)) {
                    base = 65;
                }
                int plainn = plainletter - base; //shifting from unicode to 0-25

                plainn = (plainn + keywordn) % 26; // applying key and including wraparound
                plainn += base; //change them back to original
                char newLetter = (char) plainn; //character of the unicode

                cipherText += newLetter;
            } else {
                cipherText += plainText.charAt(i);
            }
        }

        return cipherText;
    }

    public static String decode(String cipherText, String keyword) {
        String plainText = "";
        
        String nkey = "";

        int base = 97;
        int k = 0;
        int cipheri = 0;
        while (cipheri < cipherText.length()) {
            if (Character.isLetter(cipherText.charAt(cipheri))) {
                nkey += keyword.substring(k, k+1);
                if (nkey.length() == cipherText.length()) {
                    break;
                }
                k = (k + 1) % keyword.length();
                cipheri++;
            } else {
                nkey += cipherText.substring(cipheri, cipheri+1);

                if (nkey.length() == cipherText.length()) {
                    break;
                }
                cipheri++;
            }
        }
        
        for (int i = 0; i < cipherText.length(); i++) {
            if (Character.isLetter(cipherText.charAt(i))) {
                //finds the index of keyword letters
                char letter = nkey.charAt(i); //same as substring
                base = 97;
                if (Character.isUpperCase(letter)) {
                    base = 65;
                }
                int keywordn = letter - base; //shifting from unicode to 0-25

                //finds the index of plaintext
                char cipherletter = cipherText.charAt(i); //same as substring
                base = 97;
                if (Character.isUpperCase(cipherletter)) {
                    base = 65;
                }
                int ciphern = cipherletter - base; //shifting from unicode to 0-25

                ciphern = (26 + (ciphern - keywordn)) % 26; // applying key and including wraparound
                ciphern += base; //change them back to original
                char newLetter = (char) ciphern; //character of the unicode

                plainText += newLetter;
            } else {
                plainText += cipherText.charAt(i);
            }
        }

    
        return plainText;
    }

    
}