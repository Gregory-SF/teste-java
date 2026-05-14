package br.com.calendario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.YearMonth;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class CalendarioServiceTest {

    private final CalendarioService service = new CalendarioService();

    @Test
    void semParametrosUsaMesAtual() {
        String output = service.getCalendario();
        YearMonth now = YearMonth.now();
        String header = now.getYear() + "-" + String.format("%02d", now.getMonthValue());
        assertTrue(output.startsWith(header));
    }

    @Test
    void umParametroRepresentaAno() {
        String output = service.getCalendario("2022");
        assertTrue(output.contains("2022-01"));
        assertTrue(output.contains("2022-12"));
    }

    @Test
    void doisParametrosRepresentamMesEAno() {
        String output = service.getCalendario("2", "2024");
        List<Integer> days = parseDays(output);
        assertEquals(29, days.size());
        assertTrue(days.contains(29));
    }

    @Test
    void reformaGregorianaRemoveDezDias() {
        String output = service.getCalendario("9", "1752");
        List<Integer> days = parseDays(output);
        assertEquals(20, days.size());
        assertTrue(days.contains(4));
        assertTrue(days.contains(15));
        assertTrue(days.stream().noneMatch(d -> d >= 5 && d <= 14));
    }

    @Test
    void mesInvalidoLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> service.getCalendario("13", "2022"));
    }

    @Test
    void anoInvalidoLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> service.getCalendario("0"));
    }

    @Test
    void anoNaoNumericoLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> service.getCalendario("abcd"));
    }

    @Test
    void varargsIgnoraParametrosExtras() {
        String output = service.getCalendario("3", "2022", "extra", "ignored");
        String expected = service.getCalendario("3", "2022");
        assertEquals(expected, output);
    }

    @Test
    void varargsComUmParametroUsaAno() {
        String output = service.getCalendario(new String[] {"25"});
        assertTrue(output.startsWith("25"));
    }

    private List<Integer> parseDays(String output) {
        String[] lines = output.split("\\R");
        String dayPart = lines[1].replace("DAYS: ", "").trim();
        if (dayPart.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(dayPart.split("\\s+"))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    }
}
