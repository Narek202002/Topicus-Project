package topicus5.somtoday.service;

import java.io.IOException;
import java.security.*;
import java.security.MessageDigest;
/**
 * Hasher service.
 */
public class Hasher {
    /**
     * Hash a text using SHA-256.
     * @param text the text
     * @return the hash
     */
    public String hash(String text) {
        try {
            final MessageDigest digest = MessageDigest.getInstance("SHA-256");
            final byte[] hash = digest.digest(text.getBytes("UTF-8"));
            final StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                final String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (IOException | NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Hasher hasher = new Hasher();
        System.out.println(hasher.hash("password"));
    }
}
