import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NextDayCalculatorTest {

    @Test
    void findNextDay1Jan2018() {
        String result = NextDayCalculator.findNextDay(1,1,2018);
        assertEquals("2/1/2018", result);
    }

    @Test
    void findNextDay31Jan2018() {
        String result = NextDayCalculator.findNextDay(31,1,2018);
        assertEquals("1/2/2018", result);
    }

    @Test
    void findNextDay28Feb2018() {
        String result = NextDayCalculator.findNextDay(28,2,2018);
        assertEquals("1/3/2018", result);
    }

    @Test
    void findNextDay29Feb2020() {
        String result = NextDayCalculator.findNextDay(29,2,2020);
        assertEquals("1/3/2020", result);
    }

    @Test
    void findNextDay31Dec2018() {
        String result = NextDayCalculator.findNextDay(31,12,2018);
        assertEquals("1/1/2019", result);
    }
}