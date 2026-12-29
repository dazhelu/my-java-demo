package pojo;

import java.math.BigDecimal;

public class Fruit {
    private String id;
    private String name;
    private BigDecimal price;
    private BigDecimal discount;
    private BigDecimal weight;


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

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getWeight() {
        return this.weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
}
