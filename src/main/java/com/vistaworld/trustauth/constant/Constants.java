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
        public static final String VERIFICATION_CODE_KEY = ":VERIFICATION_CODE";

    }

    class ErrorResponseConstants {
        private ErrorResponseConstants() {
            throw new AssertionError();
        }

        public static final String ACCOUNT_ALREADY_EXISTS_WITH_GIVEN_USERNAME = "Account already exists with the given username";
        public static final String ACCOUNT_NOT_FOUND = "Account not found";
        public static final String ACCOUNT_ALREADY_VERIFIED = "Account already verified";
        public static final String INVALID_OR_EXPIRED_VERIFICATION_CODE = "Invalid or expired verification code";
    }


}