package com.vistaworld.trustauth.security.config;

import com.vistaworld.trustauth.utils.ApplicationUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        throw new UnsupportedOperationException("Use ApplicationUtil.generateHash() to generate password hashes");
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {

        if (rawPassword == null || encodedPassword == null) {
            return false;
        }

        String[] credentials = encodedPassword.split(":", 2);

        if (credentials.length != 2 || credentials[0].isBlank() || credentials[1].isBlank()) {
            return false;
        }

        try {
            return ApplicationUtil.verifyHash(rawPassword.toString(), credentials[0], credentials[1]);
        } catch (Exception exception) {
            throw new IllegalStateException("Password verification failed", exception);
        }
    }
}
