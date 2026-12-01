package com.napier.sem;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the language speakers report (#62).
 * These do not need a database connection.
 */
public class LanguageSpeakersTest {
    static App app;

    @BeforeAll
    static void init() {
        app = new App();
    }

    private static Language language(String name, long speakers, double percentage) {
        Language language = new Language();
        language.setLanguage(name);
        language.setTotalSpeakers(speakers);
        language.setPercentage(percentage);
        return language;
    }

    @Test
    void formatShowsSpeakerCountAndPercentage() {
        String row = app.formatLanguageSpeakers(language("Chinese", 1191843539L, 19.6067));
        assertTrue(row.startsWith("Chinese"), row);
        assertTrue(row.contains("1,191,843,539"), row);
        // Percentage is kept to two decimal places, not truncated to a whole number
        assertTrue(row.endsWith("19.61%"), row);
    }

    @Test
    void formatShowsSmallPercentage() {
        String row = app.formatLanguageSpeakers(language("Arabic", 233839239L, 3.8468));
        assertTrue(row.contains("233,839,239"), row);
        assertTrue(row.endsWith("3.85%"), row);
    }

    @Test
    void printLanguageSpeakersNull() {
        app.printLanguageSpeakers(null);
    }

    @Test
    void printLanguageSpeakersEmpty() {
        app.printLanguageSpeakers(new ArrayList<>());
    }

    @Test
    void printLanguageSpeakersContainsNull() {
        ArrayList<Language> languages = new ArrayList<>();
        languages.add(language("English", 347077867L, 5.7097));
        languages.add(null);
        app.printLanguageSpeakers(languages);
    }

    @Test
    void printLanguageSpeakers() {
        ArrayList<Language> languages = new ArrayList<>();
        languages.add(language("Chinese", 1191843539L, 19.6067));
        languages.add(language("Hindi", 405633070L, 6.6730));
        languages.add(language("Spanish", 355029462L, 5.8405));
        languages.add(language("English", 347077867L, 5.7097));
        languages.add(language("Arabic", 233839239L, 3.8468));
        app.printLanguageSpeakers(languages);
    }

    @Test
    void getLanguageSpeakersWithoutConnectionReturnsNull() {
        // No connect() call, so the query fails and the method reports it
        assertNull(new App().getLanguageSpeakers());
    }
}
