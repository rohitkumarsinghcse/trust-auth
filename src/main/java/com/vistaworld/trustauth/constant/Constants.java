package com.vistaworld.trustauth.constant;

public interface Constants {

    class ApiVersioning {

        private ApiVersioning() {

            throw new AssertionError();
        }

        public static final String API = "api";
        public static final String SLASH = "/";
        public static final String VERSION_V1 = "v1";
    }

    class EndPoints {
        private EndPoints() {
            throw new AssertionError();
        }

        public static final String AUTH = "auth";
        public static final String SIGN_UP = "sign-up";


    }

    class ApplicationConstants {
        private ApplicationConstants() {
            throw new AssertionError();
        }

        public static final int SALT_LENGTH = 16;
        public static final int ITERATIONS = 600000;
        public static final int KEY_LENGTH = 256;
        public static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    }


}