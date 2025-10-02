package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("덧셈 기능")
    class AddOperation {
        @Test
        void 두_양수를_더한다() {
            assertThat(calculator.add(2, 3)).isEqualTo(5);
        }

        @Test
        void 음수와_양수를_더한다() {
            assertThat(calculator.add(-2, 3)).isEqualTo(1);
        }

        @Test
        void 영과_수를_더한다() {
            assertThat(calculator.add(0, 5)).isEqualTo(5);
        }
    }

    @Nested
    class SubtractOperation {
        @Test
        void 큰_수에서_작은_수를_뺀다() {
            assertThat(calculator.subtract(5, 3)).isEqualTo(2);
        }

        @Test
        void 같은_수를_뺀다() {
            assertThat(calculator.subtract(5, 5)).isEqualTo(0);
        }

        @Test
        void 작은_수에서_큰_수를_뺀다() {
            assertThat(calculator.subtract(3, 5)).isEqualTo(-2);
        }

        @Nested
        class MultiplyOperation {

            @Test
            @DisplayName("두 양수를 곱한다")
            void 두_양수를_곱한다() {
                assertThat(calculator.multiply(2, 3)).isEqualTo(6);
            }

            @Test
            @DisplayName("0과 수를 곱한다")
            void 영과_수를_곱한다() {
                assertThat(calculator.multiply(0, 5)).isEqualTo(0);
            }

            @Test
            @DisplayName("음수와 양수를 곱한다")
            void 음수와_양수를_곱한다() {
                assertThat(calculator.multiply(-2, 3)).isEqualTo(-6);
            }
        }

        @Nested
        class DivideOperation {

            @Test
            @DisplayName("나누어 떨어지는 수를 나눈다")
            void 나누어_떨어지는_수를_나눈다() {
                assertThat(calculator.divide(6, 3)).isEqualTo(2);
            }

            @Test
            @DisplayName("나누어 떨어지지 않는 수를 나눈다")
            void 나누어_떨어지지_않는_수를_나눈다() {
                assertThat(calculator.divide(5, 2)).isEqualTo(2);
            }

            @Test
            @DisplayName("음수를 나눈다")
            void 음수를_나눈다() {
                assertThat(calculator.divide(-6, 3)).isEqualTo(-2);
            }

            @Test
            @DisplayName("0으로 나누면 예외가 발생한다")
            void 영으로_나누면_예외가_발생한다() {
                assertThatThrownBy(() -> calculator.divide(5, 0))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("0으로 나눌 수 없습니다");
            }
        }
    }
    /* @Test
    void 두_정수를_더한_결과를_반환한다() {
        Calculator calculator = new Calculator();

        int result = calculator.add(2, 3);

        assertThat(result).isEqualTo(5);
    }

    @Test
    void 다른_숫자들도_정확히_더해진다() {
        Calculator calculator = new Calculator();

        assertThat(calculator.add(1, 1)).isEqualTo(2);
        assertThat(calculator.add(0, 5)).isEqualTo(5);
        assertThat(calculator.add(-2, 3)).isEqualTo(1);
    }

    @Test
    void 두_정수를_뺀_결과를_반환한다() {
        Calculator calculator = new Calculator();

        assertThat(calculator.subtract(5, 3)).isEqualTo(2);
        assertThat(calculator.subtract(1, 1)).isEqualTo(0);
        assertThat(calculator.subtract(3, 5)).isEqualTo(-2);
    }

    @Test
    void 두_정수를_곱한_결과를_반환한다() {
        Calculator calculator = new Calculator();

        assertThat(calculator.multiply(2, 3)).isEqualTo(6);
        assertThat(calculator.multiply(0, 5)).isEqualTo(0);
        assertThat(calculator.multiply(-2, 3)).isEqualTo(-6);
    }

    @Test
    void 두_정수를_나눈_결과를_반환한다() {
        Calculator calculator = new Calculator();

        assertThat(calculator.divide(6, 3)).isEqualTo(2);
        assertThat(calculator.divide(5, 2)).isEqualTo(2);
        assertThat(calculator.divide(-6, 3)).isEqualTo(-2);
    }

    @Test
    void 영으로_나누면_예외가_발생한다() {
        Calculator calculator = new Calculator();

        assertThatThrownBy(() -> calculator.divide(5, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("0으로 나눌 수 없습니다");
    } */
}
