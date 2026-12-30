package util;

import pojo.Fruit;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FruitCalculationUtil {
    /**
     *计算全部水果金额
     * @param fruits 全部水果
     * @return 全部水果金额
     */
    public BigDecimal CalculateTheTotalPriceOfFruits(List<Fruit> fruits){
        if (fruits == null && fruits.isEmpty())
            return new BigDecimal("0");
        BigDecimal totalPriceOfFruits = new BigDecimal("0");
        for (Fruit fruit:fruits){
            totalPriceOfFruits = totalPriceOfFruits.add(fruit.calculatePrice());
        }
        return totalPriceOfFruits;
    }

    /**
     * 总价减去优惠的金额
     * @param totalPrice 全部水果金额
     * @param reduceAmt 减少的金额
     * @return 最终应付金额
     */
    public BigDecimal priceAfterFullReduction(BigDecimal totalPrice, BigDecimal reduceAmt){
        if (totalPrice != null && reduceAmt != null ){
            return totalPrice.subtract(reduceAmt);
        }
        return totalPrice;
    }

    /**
     * 计算满足减少多少金额
     * @param FULL_DISCOUNT_LIST 满减参考列表
     * @param totalPrice 全部水果金额
     * @return 应该减少金额
     */
    public BigDecimal calculateDiscount(Map<BigDecimal, BigDecimal> FULL_DISCOUNT_LIST, BigDecimal totalPrice){
        List<BigDecimal> DISCOUNT_LIST = FULL_DISCOUNT_LIST.keySet().stream().collect(Collectors.toList());
        //简单排序
        DISCOUNT_LIST.sort(Comparator.naturalOrder());
        for(BigDecimal discount: DISCOUNT_LIST){
            if (totalPrice.compareTo(discount) >= 0)
                //获取满减金额
                return FULL_DISCOUNT_LIST.get(discount);
        }
        return new BigDecimal("0");
    }


}
