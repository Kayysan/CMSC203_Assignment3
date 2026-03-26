package Assignment3_Crypto_st;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CryptoManagerTestStudent {

	@Test
    public void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD"));
        assertTrue(CryptoManager.isStringInBounds("CMSC203 TEST!"));
        assertTrue(CryptoManager.isStringInBounds("1234567890"));
        
        assertFalse(CryptoManager.isStringInBounds("hello world"));
        assertFalse(CryptoManager.isStringInBounds("HELLO WORLd"));
        assertFalse(CryptoManager.isStringInBounds("TESTING {FAIL}")); 
        // '{' and '}' are out of bounds
    }

    @Test
    public void testVigenereEncryptionAndDecryption() {
        assertEquals("The selected string is not in bounds, Try again.", 
                CryptoManager.vigenereEncryption("lowercase", "KEY"));
        
        String plainText = "THIS IS A VIGENERE TEST STRING";
        String key = "CMSC";
        
        String encrypted = CryptoManager.vigenereEncryption(plainText, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        
        assertNotEquals(plainText, encrypted);
        assertEquals(plainText, decrypted);
    }

    @Test
    public void testPlayfairEncryptionAndDecryption() {
        assertEquals("The selected string is not in bounds, Try again.", 
                CryptoManager.playfairEncryption("hello", "KEY"));
        
        String plainTextEven = "PLAYFAIR CIPHER!"; // Length 16
        String key = "SECURITY";
        
        String encryptedEven = CryptoManager.playfairEncryption(plainTextEven, key);
        String decryptedEven = CryptoManager.playfairDecryption(encryptedEven, key);
        
        assertNotEquals(plainTextEven, encryptedEven);
        assertEquals(plainTextEven, decryptedEven);
        
        String plainTextOdd = "ODD LENGTH STRING"; // Length 17
        
        String encryptedOdd = CryptoManager.playfairEncryption(plainTextOdd, key);
        String decryptedOdd = CryptoManager.playfairDecryption(encryptedOdd, key);
        
        assertNotEquals(plainTextOdd, encryptedOdd);
        assertEquals(plainTextOdd, decryptedOdd);
    }

    @Test
    public void testCaesarEncryptionAndDecryption() {
        assertEquals("The selected string is not in bounds, Try again.", 
                CryptoManager.caesarEncryption("fail test", 3));
        
        assertEquals("DEF", CryptoManager.caesarEncryption("ABC", 3));
        assertEquals("ABC", CryptoManager.caesarDecryption("DEF", 3));
        
        assertEquals(" ", CryptoManager.caesarEncryption("_", 1));
        assertEquals("_", CryptoManager.caesarDecryption(" ", 1));
        
        String plainText = "CAESAR CIPHER ROUND TRIP TEST";
        int largeKey = 99; // Will test the modulo logic
        
        String encrypted = CryptoManager.caesarEncryption(plainText, largeKey);
        String decrypted = CryptoManager.caesarDecryption(encrypted, largeKey);
        
        assertNotEquals(plainText, encrypted);
        assertEquals(plainText, decrypted);
    }
}
