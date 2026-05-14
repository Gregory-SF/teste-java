package br.com.irpf;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class IRPFCalculator {
    private static final BigDecimal ZERO = new BigDecimal("0.00");

    private static final BigDecimal LIMIT_1 = new BigDecimal("1903.98");
    private static final BigDecimal LIMIT_2 = new BigDecimal("2826.65");
    private static final BigDecimal LIMIT_3 = new BigDecimal("3751.05");
    private static final BigDecimal LIMIT_4 = new BigDecimal("4664.68");

    private static final BigDecimal RATE_1 = new BigDecimal("0.075");
    private static final BigDecimal RATE_2 = new BigDecimal("0.15");
    private static final BigDecimal RATE_3 = new BigDecimal("0.225");
    private static final BigDecimal RATE_4 = new BigDecimal("0.275");

    private static final BigDecimal DEDUCTION_1 = new BigDecimal("142.80");
    private static final BigDecimal DEDUCTION_2 = new BigDecimal("354.80");
    private static final BigDecimal DEDUCTION_3 = new BigDecimal("636.13");
    private static final BigDecimal DEDUCTION_4 = new BigDecimal("869.36");

    public BigDecimal calcular(BigDecimal rendaMensal) {
        if (rendaMensal == null) {
            throw new IllegalArgumentException("rendaMensal cannot be null");
        }
        if (rendaMensal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("rendaMensal cannot be negative");
        }

        if (rendaMensal.compareTo(LIMIT_1) <= 0) {
            return ZERO;
        }
        if (rendaMensal.compareTo(LIMIT_2) <= 0) {
            return calculaComAliquota(rendaMensal, RATE_1, DEDUCTION_1);
        }
        if (rendaMensal.compareTo(LIMIT_3) <= 0) {
            return calculaComAliquota(rendaMensal, RATE_2, DEDUCTION_2);
        }
        if (rendaMensal.compareTo(LIMIT_4) <= 0) {
            return calculaComAliquota(rendaMensal, RATE_3, DEDUCTION_3);
        }
        return calculaComAliquota(rendaMensal, RATE_4, DEDUCTION_4);
    }

    private BigDecimal calculaComAliquota(BigDecimal renda, BigDecimal aliquota, BigDecimal deducao) {
        BigDecimal imposto = renda.multiply(aliquota).subtract(deducao);
        if (imposto.signum() < 0) {
            imposto = BigDecimal.ZERO;
        }
        return imposto.setScale(2, RoundingMode.HALF_UP);
    }
}
