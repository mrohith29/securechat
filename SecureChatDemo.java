import javax.crypto.SecretKey;
import java.security.*;
import javax.crypto.Cipher;
import java.util.Base64;

public class SecureChatDemo {

    public static void main(String[] args) throws Exception {
        // Step 1: Generate RSA key pairs for Alice and Bob
        RSAKeyPairGenerator aliceRSA = new RSAKeyPairGenerator();
        RSAKeyPairGenerator bobRSA = new RSAKeyPairGenerator();

        // Step 2: Alice generates AES key and encrypts it with Bob’s RSA public key
        SecretKey aesKey = AESUtil.generateAESKey();
        Cipher rsaCipher = Cipher.getInstance("RSA");
        rsaCipher.init(Cipher.ENCRYPT_MODE, bobRSA.getPublicKey());
        byte[] encryptedAESKey = rsaCipher.doFinal(aesKey.getEncoded());

        // Step 3: Bob decrypts AES key using his private key
        rsaCipher.init(Cipher.DECRYPT_MODE, bobRSA.getPrivateKey());
        byte[] decryptedAESKey = rsaCipher.doFinal(encryptedAESKey);
        SecretKey bobAESKey = AESUtil.decodeKey(decryptedAESKey);

        // Step 4: Alice sends encrypted message using AES
        String message = "Hello Bob, this is a secure message!";
        String encryptedMsg = AESUtil.encrypt(message, aesKey);

        // Step 5: Bob decrypts the message using his AES key
        String decryptedMsg = AESUtil.decrypt(encryptedMsg, bobAESKey);

        System.out.println("Encrypted Message: " + encryptedMsg);
        System.out.println("Decrypted Message: " + decryptedMsg);
    }
}
