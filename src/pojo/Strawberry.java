package pojo;

import java.math.BigDecimal;

public class Strawberry extends Fruit{

    public static final String NAME = "strawberry";
    public static final BigDecimal UNIT_PRICE = new BigDecimal("13");
    public Strawberry() {
        super(NAME, UNIT_PRICE);
    }
}
