package pojo;

import java.math.BigDecimal;

public class Mango extends Fruit{
    public static final String NAME = "mango";
    public static final BigDecimal UNIT_PRICE = new BigDecimal("20");
    public Mango() {
        super(NAME, UNIT_PRICE);
    }
}
