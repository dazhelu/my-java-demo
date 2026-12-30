package cart;



import pojo.Fruit;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 购物车中的一条明细：某种水果 × 斤数 × 该商品的折扣。
 */
public final class CartItem {

    private Fruit fruit;
    private BigDecimal weight;
    private BigDecimal discount;
    private Boolean discountedProducts = false;


    public CartItem(Fruit fruit, BigDecimal weight, BigDecimal discount, Boolean discountedProducts) {
        Objects.requireNonNull(fruit, "水果不能为空");
        if (weight.compareTo(new BigDecimal("0")) < 0) {
            throw new IllegalArgumentException("购买斤数必须为大于等于 0 的整数: " + weight);
        }
        this.fruit = fruit;
        this.weight = weight;
        this.discount = discount == null ? new BigDecimal("0") : discount;
        this.discountedProducts = discountedProducts;
    }

    public Fruit getFruit() {
        return this.fruit;
    }

    public BigDecimal getWeight() {
        return this.weight;
    }

    public BigDecimal getDiscount() {
        return this.discount;
    }

    public Boolean getDiscountedProducts() {
        return this.discountedProducts;
    }

    /** 折扣前小计：单价 × 斤数。 */
    public BigDecimal originalSubtotal() {
        return fruit.originalCost(this.weight);
    }

    /** 折扣后小计（单品促销之后），保留两位小数（精确到分）。 */
    public BigDecimal discountedSubtotal() {
        BigDecimal result = originalSubtotal();
        if (discountedProducts){
            result = originalSubtotal().multiply(this.discount);
        }
        return result.setScale(2, RoundingMode.HALF_UP);
    }
}
