public class CaesarCipher {
    public static void main (String[] args) {
        System.out.println(encode("Hello World", 5));
        System.out.println(decode("Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy."));
    }
    
    public static String encode(String plainText, int key) {
        //Character.isUpperCase( ); 
        //Character.isLetter( );
        String cipherText = "";
        int base = 97;
        for (int i = 0; i < plainText.length(); i++) {
            char letter = plainText.charAt(i); //same as substring
            if (Character.isLetter(letter)) {
                base = 97;
                if (Character.isUpperCase(letter)) {
                    base = 65;
                }
                int n = letter - base; //shifting from unicode to 0-25
                n = (n + key) % 26; // applying key and including wraparound
                n += base; //change them back to original
                char newLetter = (char) n; //character of the unicode
            
                cipherText += newLetter;
            } else {
                cipherText += letter;
            }
            
        }
        
        return cipherText;
    }

    public static String decode(String cipherText) {
        int key = 0;
        int base = 97;
        for (key = 0; key < 26; key++) {
            String plainText = "";
            for (int i = 0; i < cipherText.length(); i++) {
                char letter = cipherText.charAt(i); //same as substring
                if (Character.isLetter(letter)) {
                    base = 97;
                    if (Character.isUpperCase(letter)) {
                        base = 65;
                    }
                    int n = letter - base; //shifting from unicode to 0-25
                    n = (26 + (n - key)) % 26; // applying key and including wraparound and
                                            //makes sure that n will not be negative # % 26
                                            //ex)30 - 10 degrees = 30 + 350 - 360 degrees
                    n += base; //change them back to original
                    char newLetter = (char) n; //character of the unicode
            
                    plainText += newLetter;
                } else {
                    plainText += letter;
                }
            }
            System.out.println(plainText);
        }
        return "";
    
    }
}