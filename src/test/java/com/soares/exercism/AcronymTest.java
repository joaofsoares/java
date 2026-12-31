package com.soares.exercism;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AcronymTest {

    @Test
    @DisplayName("basic")
    public void basic() {
        assertEquals("PNG", new Acronym("Portable Network Graphics").get());
    }

    @Test
    @DisplayName("lowercase words")
    public void lowercaseWords() {
        assertEquals("ROR", new Acronym("Ruby on Rails").get());
    }

    @Test
    @DisplayName("punctuation")
    public void punctuation() {
        assertEquals("FIFO", new Acronym("First In, First Out").get());
    }

    @Test
    @DisplayName("all caps word")
    public void allCapsWord() {
        assertEquals("GIMP", new Acronym("GNU Image Manipulation Program").get());
    }

    @Test
    @DisplayName("punctuation without whitespace")
    public void punctuationWithoutWhitespace() {
        assertEquals("CMOS", new Acronym("Complementary metal-oxide semiconductor").get());
    }

    @Test
    @DisplayName("very long abbreviation")
    public void veryLongAbbreviation() {
        assertEquals("ROTFLSHTMDCOALM", new Acronym("Rolling On The Floor Laughing So Hard That My Dogs Came Over And "
                + "Licked Me").get());
    }

    @Test
    @DisplayName("consecutive delimiters")
    public void consecutiveDelimiters() {
        assertEquals("SIMUFTA", new Acronym("Something - I made up from thin air").get());
    }

    @Test
    @DisplayName("apostrophes")
    public void apostrophes() {
        assertEquals("HC", new Acronym("Halley's Comet").get());
    }

    @Test
    @DisplayName("underscore emphasis")
    public void underscoreEmphasis() {
        assertEquals("TRNT", new Acronym("The Road _Not_ Taken").get());
    }

}
