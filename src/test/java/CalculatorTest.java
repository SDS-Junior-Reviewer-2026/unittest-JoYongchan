import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {

    @Mock
    Adder mockAdder = mock(Adder.class);

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        when(mockAdder.add(anyInt(), anyInt())).thenAnswer(invocation -> {
            int firstArgument = invocation.getArgument(0);
            int secondArgument = invocation.getArgument(1);
            return firstArgument + secondArgument;
        });
    }

    @Test
    void addTest() {
        assertThat(calculator.add(1, 1)).isEqualTo(2);
        assertThat(calculator.add(10, 15)).isEqualTo(25);
        verify(mockAdder, times(1)).add(1, 1);

    }

    @Test
    void subtractTest() {
        assertThat(calculator.subtract(1, 1)).isEqualTo(0);
        assertThat(calculator.subtract(10, 5)).isEqualTo(5);
        verify(mockAdder, times(1)).add(10, -5);
    }

    @Test
    void multiplyTest() {
        assertThat(calculator.multiply(3, 5)).isEqualTo(15);
        verify(mockAdder, times(5)).add(anyInt(), eq(1));
        verify(mockAdder, times(5)).add(anyInt(), eq(3));
    }
}