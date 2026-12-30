package com.example.supermarket;

import org.junit.jupiter.api.Test;
import pojo.Apple;
import pojo.Fruit;
import pojo.Mango;
import pojo.Strawberry;
import util.FruitCalculationUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * 购物车计价单元测试（JUnit 5）。
 * <p>
 * 在 IDE 中直接右键运行本类，或使用 mvn test。
 */
class ShoppingCartTest {

    //水果价格参考表
    private static Map<String, BigDecimal> PRICE_LIST= new HashMap<>();
    //水果折扣参考表
    private static Map<String, BigDecimal> DISCOUNT_LIST= new HashMap<>();
    //满减参考表
    private static Map<BigDecimal, BigDecimal> FULL_DISCOUNT_LIST = new HashMap<>();
    //计算总共价格工具类
    private final static FruitCalculationUtil fruitCalculationUtil;

    //配置参考列表
    static {

        PRICE_LIST.put("apple", new BigDecimal("8"));
        PRICE_LIST.put("mango", new BigDecimal("20"));
        PRICE_LIST.put("strawberry", new BigDecimal("13"));

        DISCOUNT_LIST.put("apple", new BigDecimal("1"));
        DISCOUNT_LIST.put("strawberry", new BigDecimal("0.8"));
        DISCOUNT_LIST.put("mango", new BigDecimal("1"));

        FULL_DISCOUNT_LIST.put(new BigDecimal("100"), new BigDecimal("10"));
        fruitCalculationUtil = new FruitCalculationUtil();
    }

    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "期望 " + expected + " 但实际为 " + actual);
    }

    //题目一测试,苹果8斤，草莓8斤，苹果8元/斤，草莓 13 元/斤，期望值168块
    @Test
     void  topic1_1(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(strawberry);
        assertAmount("168", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目一测试,苹果10斤，草莓0斤，苹果8元/斤，草莓 13 元/斤，期望值80块
    @Test
    void  topic1_2(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), new BigDecimal("1"), new BigDecimal("10"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), new BigDecimal("1"), new BigDecimal("0"));
        fruits.add(strawberry);
        assertAmount("80", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目二测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤，期望值328块
    @Test
     void topic2_1(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(mango);
        assertAmount("328", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目二测试,苹果0斤，草莓8斤，芒果10斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤，期望值264块
    @Test
    void topic2_2(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), new BigDecimal("1"), new BigDecimal("0"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), new BigDecimal("1"), new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), new BigDecimal("1"), new BigDecimal("10"));
        fruits.add(mango);
        assertAmount("304", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目三测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，期望值307.2块
    @Test
    void topic3_1(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), DISCOUNT_LIST.get("apple"), new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), DISCOUNT_LIST.get("strawberry"), new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), DISCOUNT_LIST.get("mango"), new BigDecimal("8"));
        fruits.add(mango);
        assertAmount("307.2", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目三测试,苹果0斤，草莓8斤，芒果0斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，期望值83.2块
    @Test
    void topic3_2(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), DISCOUNT_LIST.get("apple"), new BigDecimal("0"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), DISCOUNT_LIST.get("strawberry"), new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), DISCOUNT_LIST.get("mango"), new BigDecimal("0"));
        fruits.add(mango);
        assertAmount("83.2", fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits));
    }

    //题目四测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格307.2，期望值297.2块
    @Test
    void topic4(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), DISCOUNT_LIST.get("apple"), new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), DISCOUNT_LIST.get("strawberry"), new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), DISCOUNT_LIST.get("mango"), new BigDecimal("8"));
        fruits.add(mango);
        BigDecimal totalPrice = fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
        assertAmount("297.2", fruitCalculationUtil.priceAfterFullReduction(totalPrice, fruitCalculationUtil.calculateDiscount(FULL_DISCOUNT_LIST, totalPrice)));
    }

    //题目四测试,苹果0斤，草莓2斤，芒果4斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格100.8，期望值90.8块
    @Test
    void topic4_2(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), DISCOUNT_LIST.get("apple"), new BigDecimal("0"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), DISCOUNT_LIST.get("strawberry"), new BigDecimal("2"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), DISCOUNT_LIST.get("mango"), new BigDecimal("4"));
        fruits.add(mango);
        BigDecimal totalPrice = fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
        assertAmount("90.8", fruitCalculationUtil.priceAfterFullReduction(totalPrice, fruitCalculationUtil.calculateDiscount(FULL_DISCOUNT_LIST, totalPrice)));
    }

    //题目四测试,苹果0斤，草莓2斤，芒果3斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格80.8，期望值80.8块
    @Test
    void topic4_3(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple("apple", PRICE_LIST.get("apple"), DISCOUNT_LIST.get("apple"), new BigDecimal("0"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry("strawberry", PRICE_LIST.get("strawberry"), DISCOUNT_LIST.get("strawberry"), new BigDecimal("2"));
        fruits.add(strawberry);
        Mango mango = new Mango("mango", PRICE_LIST.get("mango"), DISCOUNT_LIST.get("mango"), new BigDecimal("3"));
        fruits.add(mango);
        BigDecimal totalPrice = fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
        assertAmount("80.8", fruitCalculationUtil.priceAfterFullReduction(totalPrice, fruitCalculationUtil.calculateDiscount(FULL_DISCOUNT_LIST, totalPrice)));
    }
}
