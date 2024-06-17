package topicus5.somtoday.service;

import java.security.*;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.SecretKeyFactory;
import java.security.spec.InvalidKeySpecException;
public class Hasher {

    private static String createStrongPasswordHash(String password, byte[] salt) throws NoSuchAlgorithmException, InvalidKeySpecException{
        int itr = 500;
        char[] charArr = password.toCharArray();
        byte[] saltArr = null;
        if(salt == null){
            saltArr = obtainSalt();
        }
        else{
            saltArr = salt;
        }


        PBEKeySpec pbeKeySpec = new PBEKeySpec(charArr, saltArr, itr, 64*8);

        SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");

        byte[] hashArr = secKeyFact.generateSecret(pbeKeySpec).getEncoded();
        return itr + ':' + intoHex(saltArr) + ":" + intoHex(hashArr);
    }

    private static byte[] obtainSalt() throws NoSuchAlgorithmException{
        SecureRandom secRand = SecureRandom.getInstance("SHA1PRNG");
        byte[] saltArr = new byte[16];
        secRand.nextBytes(saltArr);
        return saltArr;
    }

    private static String intoHex(byte[] arr) throws NoSuchAlgorithmException{
        BigInteger bInt = new BigInteger(1, arr);
        String hexStr = bInt.toString(16);
        int paddingLen = (arr.length * 2) - hexStr.length();
        if(paddingLen > 0){
            return String.format("%0" + paddingLen + "d", 0) + hexStr;

        }
        return hexStr;
    }
}
