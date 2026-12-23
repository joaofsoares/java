package com.soares.strings;

public class LogLevels {

    public static String message(String logLine) {
        final String[] split = logLine.split(":"); // String[] could be replaced by 'var' keyword
        return split[1].trim();
    }

    public static String logLevel(String logLine) {
        final String[] split = logLine.split(":"); // String[] could be replaced by 'var' keyword
        String str = split[0]; // String coud be replaced by 'var' keyword
        return str.substring(1, str.length() - 1).toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }

}
