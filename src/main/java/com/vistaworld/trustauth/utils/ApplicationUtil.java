package com.vistaworld.trustauth.utils;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;

import static com.vistaworld.trustauth.constant.Constants.ApplicationConstants.*;

public class ApplicationUtil {


    private final SecureRandom secureRandom = new SecureRandom();

    public String generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        secureRandom.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    public String generateHash(String password, String salt) throws Exception {
        byte[] saltBytes = Base64.getDecoder().decode(salt);
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            byte[] hash = factory.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } finally {
            spec.clearPassword();
        }
    }

    public boolean verifyHash(String password, String salt, String storedHash) throws Exception {
        String newHash = generateHash(password, salt);
        byte[] newHashBytes = Base64.getDecoder().decode(newHash);
        byte[] storedHashBytes = Base64.getDecoder().decode(storedHash);
        return MessageDigest.isEqual(newHashBytes, storedHashBytes);
    }
}
