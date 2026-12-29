package util;

import pojo.Fruit;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FruitCalculationUtil {
    public BigDecimal CalculateTheTotalPriceOfFruits(List<Fruit> fruits){
        if (fruits == null && fruits.isEmpty())
            return new BigDecimal("0");
        BigDecimal totalPriceOfFruits = new BigDecimal("0");
        for (Fruit fruit:fruits){
            totalPriceOfFruits = totalPriceOfFruits.add(fruit.calculatePrice());
        }
        return totalPriceOfFruits;
    }

    public BigDecimal priceAfterFullReduction(BigDecimal totalPrice, BigDecimal reduceAmt){
        if (totalPrice != null && reduceAmt != null ){
            return totalPrice.subtract(reduceAmt);
        }
        return totalPrice;
    }

    public BigDecimal calculateDiscount(Map<BigDecimal, BigDecimal> FULL_DISCOUNT_LIST, BigDecimal totalPrice){
        List<BigDecimal> DISCOUNT_LIST = FULL_DISCOUNT_LIST.keySet().stream().collect(Collectors.toList());
        DISCOUNT_LIST.sort(Comparator.naturalOrder());
        for(BigDecimal discount: DISCOUNT_LIST){
            if (totalPrice.compareTo(discount) >= 0)
                return FULL_DISCOUNT_LIST.get(discount);
        }
        return new BigDecimal("0");
    }


}
