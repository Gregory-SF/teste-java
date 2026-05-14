package br.com.irpf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IRPFCalculatorTest {

    private final IRPFCalculator calculator = new IRPFCalculator();

    static Stream<Arguments> equivalencePartitions() {
        return Stream.of(
            Arguments.of("isento", "1000.00", "0.00"),
            Arguments.of("faixa_7_5", "2000.00", "7.20"),
            Arguments.of("faixa_15", "3000.00", "95.20"),
            Arguments.of("faixa_22_5", "4000.00", "263.87"),
            Arguments.of("faixa_27_5", "7000.00", "1055.64")
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("equivalencePartitions")
    void calculaImpostoPorParticao(String nome, String renda, String esperado) {
        BigDecimal resultado = calculator.calcular(new BigDecimal(renda));
        assertEquals(new BigDecimal(esperado), resultado);
    }

    @Test
    void rejeitaRendaNegativa() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.calcular(new BigDecimal("-1.00")));
    }

    @Test
    void rejeitaRendaNula() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.calcular(null));
    }
}
