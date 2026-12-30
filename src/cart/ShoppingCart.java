package cart;

import pojo.Fruit;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class ShoppingCart {

    /** 各种数据参考表，可以升级为DB引用 */
    /** 水果折扣参考表 */
    private static Map<String, BigDecimal> DISCOUNT_LIST= new HashMap<>();
    /** 满减参考表 */
    private static Map<BigDecimal, BigDecimal> FULL_DISCOUNT_LIST = new HashMap<>();

    /** 配置参考列表 */
    static {

        DISCOUNT_LIST.put("apple", new BigDecimal("1"));
        DISCOUNT_LIST.put("strawberry", new BigDecimal("0.8"));
        DISCOUNT_LIST.put("mango", new BigDecimal("1"));

        FULL_DISCOUNT_LIST.put(new BigDecimal("100"), new BigDecimal("10"));
        FULL_DISCOUNT_LIST.put(new BigDecimal("200"), new BigDecimal("30"));
    }

    private final List<CartItem> items = new ArrayList<>();

    /** 整单促销，默认不参加。 */
    private Boolean orderPromotion = false;


    /** 添加一件商品。 */
    public ShoppingCart addItem(Fruit fruit, BigDecimal weight, Boolean discountedProducts) {
        BigDecimal discounted = new BigDecimal("1");
        if (discountedProducts){
            discounted = DISCOUNT_LIST.get(fruit.getName());
        }
        items.add(new CartItem(fruit, weight, discounted, discountedProducts));
        return this;
    }

    /** 设置整单促销策略（满减等）。 */
    public ShoppingCart orderPromotion(Boolean promotion) {
        this.orderPromotion = promotion == null ? false : promotion;
        return this;
    }

    /**
     * 整单商品金额（已应用单品折扣、尚未应用满减）。
     */
    public BigDecimal goodsAmount() {
        BigDecimal sum = BigDecimal.ZERO;
        for (CartItem item : items) {
            sum = sum.add(item.discountedSubtotal());
        }
        return sum.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 最终应付金额：先单品折扣，再整单满减。
     */
    public BigDecimal total() {
        BigDecimal totalPrice = goodsAmount();
        if (orderPromotion){
            return totalPrice.subtract(calculateDiscount(goodsAmount()));
        }else {
            return goodsAmount().setScale(2, RoundingMode.HALF_UP);
        }
    }

    /**
     * 计算满足减少多少金额
     * @param totalPrice 全部水果金额
     * @return 应该减少金额
     */
    public BigDecimal calculateDiscount(BigDecimal totalPrice){

        List<BigDecimal> DISCOUNT_LIST = this.FULL_DISCOUNT_LIST.keySet().stream().collect(Collectors.toList());
        //简单排序
        DISCOUNT_LIST.sort(Comparator.reverseOrder());
        for(BigDecimal discount: DISCOUNT_LIST){
            if (totalPrice.compareTo(discount) >= 0)
                //获取满减金额
                return FULL_DISCOUNT_LIST.get(discount);
        }
        return new BigDecimal("0");
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}
