package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class OperationHistoryTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void 마지막_연산_결과를_반환한다() {
        calculator.add(2, 3);
        calculator.multiply(4, 5);

        assertThat(calculator.getLastResult()).isEqualTo(20);
    }

    @Test
    void 초기_상태에서는_영을_반환한다() {
        assertThat(calculator.getLastResult()).isEqualTo(0);
    }

    @Test
    void 연산_이력을_초기화할_수_있다() {
        calculator.add(5, 5);
        calculator.clearHistory();

        assertThat(calculator.getLastResult()).isEqualTo(0);
    }
}
