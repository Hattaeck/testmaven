import static org.junit.jupiter.api.Assertions.*;

class BonusServiceTest {

    @org.junit.jupiter.api.Test
    void shouldCalculateForRegisteredAndUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1000_60;
        boolean registered = true;
        long expected = 30;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку (сравниваем ожидаемый и фактический):
        assertEquals(expected, actual);
    }

    @org.junit.jupiter.api.Test
    void shouldNCalculateForRegisteredAndOverLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1_000_000_60;
        boolean registered = true;
        long expected = 10;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку (сравниваем ожидаемый и фактический):
        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void shouldCalculateForUnregisteredAndUnderLimit() {
        BonusService service = new BonusService();

        long amount = 1000_00;
        boolean registered = false;
        long expected = 10;

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void shouldCalculateForUnregisteredAndOverLimit() {
        BonusService service = new BonusService();

        long amount = 10_000_000_00; // большая сумма
        boolean registered = false;
        long expected = 500; // лимит

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void shouldCalculateForRegisteredAndExactLimit() {
        BonusService service = new BonusService();

        long amount = 1_666_666_67;
        boolean registered = true;
        long expected = 500;

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void shouldReturnZeroForZeroAmount() {
        BonusService service = new BonusService();

        long amount = 0;
        boolean registered = true;
        long expected = 0;

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }


    @org.junit.jupiter.api.Test
    void shouldReturnZeroForSmallAmount() {
        BonusService service = new BonusService();

        long amount = 50_00;
        boolean registered = true;
        long expected = 1; // 3% от 50 рублей = 1, но дробную часть отбрасываем

        long actual = service.calculate(amount, registered);

        assertEquals(expected, actual);
    }












}

