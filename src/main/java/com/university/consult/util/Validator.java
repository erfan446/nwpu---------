package com.university.consult.util;

import com.university.consult.exception.InputValidationException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Validator {
    public static final DateTimeFormatter DATE_TIME_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    public static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static String requireNonEmpty(String v, String field) {
        if (v == null || v.trim().isEmpty()) throw new InputValidationException(field + "不能为空");
        return v.trim();
    }

    public static LocalDate parseDate(String v, String field) {
        try { return LocalDate.parse(requireNonEmpty(v, field), DATE_FMT); }
        catch (DateTimeParseException e) { throw new InputValidationException(field + "日期格式错误，期望yyyy-MM-dd"); }
    }

    public static LocalDateTime parseDateTime(String v, String field) {
        try { return LocalDateTime.parse(requireNonEmpty(v, field), DATE_TIME_FMT); }
        catch (DateTimeParseException e) { throw new InputValidationException(field + "日期时间格式错误，期望yyyy-MM-dd HH:mm"); }
    }
}
