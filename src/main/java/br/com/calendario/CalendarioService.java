package br.com.calendario;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class CalendarioService {

    public String getCalendario() {
        YearMonth now = YearMonth.now();
        return buildMonth(now.getYear(), now.getMonthValue());
    }

    public String getCalendario(String ano) {
        int year = parseYear(ano);
        return buildYear(year);
    }

    public String getCalendario(String mes, String ano) {
        int month = parseMonth(mes);
        int year = parseYear(ano);
        return buildMonth(year, month);
    }

    public String getCalendario(String... variosParametros) {
        if (variosParametros == null || variosParametros.length == 0) {
            return getCalendario();
        }
        if (variosParametros.length == 1) {
            return getCalendario(variosParametros[0]);
        }
        return getCalendario(variosParametros[0], variosParametros[1]);
    }

    private int parseYear(String value) {
        int year = parsePositiveInt(value, "year");
        if (year < 1 || year > 9999) {
            throw new IllegalArgumentException("year out of range");
        }
        return year;
    }

    private int parseMonth(String value) {
        int month = parsePositiveInt(value, "month");
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("month out of range");
        }
        return month;
    }

    private int parsePositiveInt(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(name + " must be numeric", ex);
        }
    }

    private String buildYear(int year) {
        StringBuilder sb = new StringBuilder();
        sb.append(year).append("\n");
        for (int month = 1; month <= 12; month++) {
            sb.append(buildMonth(year, month));
            if (month < 12) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private String buildMonth(int year, int month) {
        List<Integer> days = buildDays(year, month);
        StringBuilder sb = new StringBuilder();
        sb.append(year).append("-").append(String.format("%02d", month)).append("\n");
        sb.append("DAYS: ");
        for (int i = 0; i < days.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(days.get(i));
        }
        sb.append("\n");
        return sb.toString();
    }

    private List<Integer> buildDays(int year, int month) {
        if (year == 1752 && month == 9) {
            List<Integer> special = new ArrayList<>();
            for (int d = 1; d <= 4; d++) {
                special.add(d);
            }
            for (int d = 15; d <= 30; d++) {
                special.add(d);
            }
            return special;
        }

        int total = daysInMonth(year, month);
        List<Integer> days = new ArrayList<>(total);
        for (int d = 1; d <= total; d++) {
            days.add(d);
        }
        return days;
    }

    private int daysInMonth(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                throw new IllegalArgumentException("month out of range");
        }
    }

    private boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}
