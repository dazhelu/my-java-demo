package pojo;

import java.math.BigDecimal;

public abstract class Fruit {
    /** 水果名称 */
    private String name;
    /** 水果价格 */
    private BigDecimal price;

    public Fruit(String name, BigDecimal price){
        this.name = name;
        this.price = price;
    }



    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal originalCost(BigDecimal weight) {
        if (weight.compareTo(new BigDecimal("0")) < 0) {
            throw new IllegalArgumentException("购买斤数必须为大于等于 0 的整数: " + weight);
        }
        return price.multiply(weight);
    }


}
