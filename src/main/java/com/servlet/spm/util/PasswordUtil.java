package com.servlet.spm.util;

public class PasswordUtil {

    public static String hashPassword(String password) {
        return password;
    }


    public static boolean verifyPassword(String inputPassword, String storedPassword) {
        return inputPassword != null && inputPassword.equals(storedPassword);
    }
}