package com.vistaworld.trustauth.security.config;

import com.vistaworld.trustauth.utils.ApplicationUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        try {
            String salt = ApplicationUtil.generateSalt();
            String hash = ApplicationUtil.generateHash(rawPassword.toString(), salt);

            return salt + ":" + hash;

        } catch (Exception exception) {
            throw new IllegalStateException("Password encoding failed", exception);
        }
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        try {
            String[] parts = encodedPassword.split(":", 2);

            if (parts.length != 2) {
                return false;
            }

            String salt = parts[0];
            String storedHash = parts[1];

            return ApplicationUtil.verifyHash(rawPassword.toString(), salt, storedHash);

        } catch (Exception exception) {
            return false;
        }
    }
}