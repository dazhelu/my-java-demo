package pojo;

import java.math.BigDecimal;

public class Apple extends Fruit{
    public static final String NAME = "apple";
    public static final BigDecimal UNIT_PRICE = new BigDecimal("8");
    public Apple() {
        super(NAME, UNIT_PRICE);
    }
}
