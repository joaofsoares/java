package com.soares.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LogLevelsTest {

    @Test
    public void testGetInvalidOperationMessage() {
        final String str = LogLevels.message("[ERROR]: Invalid operation");
        assertEquals("Invalid operation", str);
    }

    @Test
    public void testGetDiskAlmostFullMessage() {
        final String str = LogLevels.message("[WARNING]:  Disk almost full\r\n");
        assertEquals("Disk almost full", str);
    }

    @Test
    public void testLogLevel() {
        final String str = LogLevels.logLevel("[ERROR]: Invalid operation");
        assertEquals("error", str);
    }

    @Test
    public void testReformat() {
        final String str = LogLevels.reformat("[INFO]: Operation completed");
        assertEquals("Operation completed (info)", str);
    }

}
