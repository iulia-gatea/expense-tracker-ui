package org.example.expensetrackerui.utils;

import java.util.prefs.Preferences;

public class JwtStorageUtil {

    private static final String JWT_KEY = "jwtToken";
    private static final Preferences prefs = Preferences.userNodeForPackage(JwtStorageUtil.class);

    public static void saveJwtToken(String token) {
        prefs.put(JWT_KEY, token);
        System.out.println(prefs.get(JWT_KEY, null));
    }

    public static String getJwtToken() {
        System.out.println(prefs.get(JWT_KEY, null));
        return prefs.get(JWT_KEY, null);
    }

    public static void clearJwtToken() {
        prefs.remove(JWT_KEY);
    }

}
