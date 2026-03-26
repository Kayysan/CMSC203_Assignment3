package Assignment3_Crypto_st;

/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */
/*
 * Class: CMSC203 
 * Instructor:Khandan Monshi
 * Description: (Give a brief description for each Class)
 * Due: MM/DD/YYYY
 * Platform/compiler:
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Kaysan Antoni
*/


public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
         //to be implemented by students
    	if (!isStringInBounds(plainText) || !isStringInBounds(key)) {
            return "The selected string is not in bounds, Try again.";
        }
        String result = "";
        for (int i = 0; i < plainText.length(); i++) {
            int plainIdx = plainText.charAt(i) - LOWER_RANGE;
            int keyIdx   = key.charAt(i % key.length()) - LOWER_RANGE;
            int encIdx   = (plainIdx + keyIdx) % RANGE;
            result += (char)(encIdx + LOWER_RANGE);
        }
        return result;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
         //to be implemented by students
    	 if (!isStringInBounds(encryptedText) || !isStringInBounds(key)) {
             return "The selected string is not in bounds, Try again.";
         }
         String result = "";
         for (int i = 0; i < encryptedText.length(); i++) {
             int encIdx   = encryptedText.charAt(i) - LOWER_RANGE;
             int keyIdx   = key.charAt(i % key.length()) - LOWER_RANGE;
             int plainIdx = (encIdx - keyIdx + RANGE) % RANGE;
             result += (char)(plainIdx + LOWER_RANGE);
         }
         return result;
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    public static String playfairEncryption(String plainText, String key) {
         //to be implemented by students
    	if (!isStringInBounds(plainText) || !isStringInBounds(key)) {
            return "The selected string is not in bounds, Try again.";
        }
 
        // Build 8x8 matrix
        char[][] matrix = new char[8][8];
        boolean[] used = new boolean[RANGE];
        int pos = 0;
 
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            int idx = c - LOWER_RANGE;
            if (!used[idx]) {
                matrix[pos / 8][pos % 8] = c;
                used[idx] = true;
                pos++;
            }
        }
        for (int i = 0; i < RANGE; i++) {
            if (!used[i]) {
                matrix[pos / 8][pos % 8] = (char)(LOWER_RANGE + i);
                used[i] = true;
                pos++;
            }
        }
 
        String text = plainText;
        if (text.length() % 2 != 0) {
            text = text + 'X';
        }
 
        String result = "";
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);
 
            int ra = 0, ca = 0, rb = 0, cb = 0;
            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) { 
                    	ra = r; ca = c; 
                    	}
                    if (matrix[r][c] == b) { 
                    	rb = r; cb = c; 
                    	}
                }
            }//end for
 
            if (ra == rb) {                         
                result += matrix[ra][(ca + 1) % 8];
                result += matrix[rb][(cb + 1) % 8];
            } 
            else if (ca == cb) {                 
                result += matrix[(ra + 1) % 8][ca];
                result += matrix[(rb + 1) % 8][cb];
            } 
            else {                                
                result += matrix[ra][cb];
                result += matrix[rb][ca];
            }
        }//end for
        return result;
    }

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {
         //to be implemented by students
    	if (!isStringInBounds(encryptedText) || !isStringInBounds(key)) {
            return "The selected string is not in bounds, Try again.";
        }
 
        // Build 8x8 matrix 
        char[][] matrix = new char[8][8];
        boolean[] used = new boolean[RANGE];
        int pos = 0;
 
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            int idx = c - LOWER_RANGE;
            if (!used[idx]) {
                matrix[pos / 8][pos % 8] = c;
                used[idx] = true;
                pos++;
            }
        }
        for (int i = 0; i < RANGE; i++) {
            if (!used[i]) {
                matrix[pos / 8][pos % 8] = (char)(LOWER_RANGE + i);
                used[i] = true;
                pos++;
            }
        }
 
        String result = "";
        for (int i = 0; i + 1 < encryptedText.length(); i += 2) {
            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);
 
            int ra = 0, ca = 0, rb = 0, cb = 0;
            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) { 
                    	ra = r; ca = c; 
                    	}
                    if (matrix[r][c] == b) { 
                    	rb = r; cb = c; 
                    	}
                }
            }
 
            if (ra == rb) {                         // Same row -> shift left
                result += matrix[ra][(ca + 7) % 8];
                result += matrix[rb][(cb + 7) % 8];
            } 
            else if (ca == cb) {                  // Same column -> shift up
                result += matrix[(ra + 7) % 8][ca];
                result += matrix[(rb + 7) % 8][cb];
            } 
            else {                                // Rectangle -> swap columns
                result += matrix[ra][cb];
                result += matrix[rb][ca];
            }
        }
 
        // take out the 'X'
        if (result.length() > 0 && result.charAt(result.length() - 1) == 'X') {
            result = result.substring(0, result.length() - 1);
        }
        
        return result;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
	//to be implemented by students
    	if (!isStringInBounds(plainText)) {
            return "The selected string is not in bounds, Try again.";
        }
        int shift = ((key % RANGE) + RANGE) % RANGE;
        String result = "";
        for (int i = 0; i < plainText.length(); i++) {
            int encIdx = (plainText.charAt(i) - LOWER_RANGE + shift) % RANGE;
            result += (char)(encIdx + LOWER_RANGE);
        }
        return result;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
	//to be implemented by students
    	if (!isStringInBounds(encryptedText)) {
            return "The selected string is not in bounds, Try again.";
        }
        int shift = ((key % RANGE) + RANGE) % RANGE;
        String result = "";
        for (int i = 0; i < encryptedText.length(); i++) {
            int plainIdx = ((encryptedText.charAt(i) - LOWER_RANGE) - shift + RANGE) % RANGE;
            result += (char)(plainIdx + LOWER_RANGE);
        }
        return result;
    }    

}
