
package com.aimvortex.pvp;

public final class DeadBotNameFormatter {

    private static final int MAX_NAME_LENGTH = 32;

    private DeadBotNameFormatter() {}

    public static String format(String name) {
        if (name == null || name.isBlank()) {
            return "Wemmbu";
        }

        String cleanName = name.trim()
            .replaceAll("[^a-zA-Z0-9_ ]", "");

        if (cleanName.isBlank()) {
            return "Wemmbu";
        }

        if (cleanName.length() > MAX_NAME_LENGTH) {
            cleanName = cleanName.substring(0, MAX_NAME_LENGTH);
        }

        return cleanName;
    }

    public static boolean isValid(String name) {
        return name != null
            && !name.isBlank()
            && format(name).equals(name.trim());
    }

    public static String getDefaultName() {
        return "Wemmbu";
    }
}
