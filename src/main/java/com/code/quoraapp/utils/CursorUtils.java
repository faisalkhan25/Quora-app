package com.code.quoraapp.utils;

import com.code.quoraapp.exceptions.CursorException;

import java.time.LocalDate;

public class CursorUtils {

    public static boolean isValidCursor(String cursor) {
        if(cursor == null || cursor.isBlank() || cursor.isEmpty()) {
            return true;
        }

        try {
            LocalDate.parse(cursor);
            return false;
        }
        catch (Exception e) {
            return true;
        }
    }

    public static LocalDate parseCursor(String cursor) {
        if(isValidCursor(cursor)) {
            throw new CursorException("Invalid cursor");
        }
        return LocalDate.parse(cursor);
    }
}
