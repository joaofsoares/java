package com.soares.exercism;

class Acronym {

    private String str;

    Acronym(String phrase) {
        this.str = get();

        String[] strs = phrase.split("[ -]");

        for (String s : strs) {
            s = s.replaceAll("[^a-zA-Z ]", "");

            if (s.length() == 0)
                continue;

            this.str += Character.toUpperCase(s.charAt(0));
        }
    }

    String get() {
        if (this.str == null) {
            this.str = "";
        }

        return this.str;
    }

}
