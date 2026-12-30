package pojo;

import java.math.BigDecimal;

public class Fruit {
    //水果名称
    private String name;
    //水果价格
    private BigDecimal price;
    //水果折扣
    private BigDecimal discount;
    //水果重量
    private BigDecimal weight;

    public Fruit(String name, BigDecimal price, BigDecimal discount, BigDecimal weight){
        this.name = name;
        this.price = price;
        this.discount = discount;
        this.weight = weight;
    }

    /**
     * 计算单种水果的金额
     * @return 单种水果的金额
     */
    public BigDecimal calculatePrice(){
        if (price != null && discount != null){
            return this.price.multiply(this.discount).multiply(this.weight);
        }
        return new BigDecimal("0");
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getDiscount() {
        return this.discount;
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

    public BigDecimal getWeight() {
        return this.weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
}
