package com.example.supermarket;

import cart.ShoppingCart;
import org.junit.jupiter.api.Test;
import pojo.Apple;
import pojo.Fruit;
import pojo.Mango;
import pojo.Strawberry;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;


/**
 * 购物车计价单元测试（JUnit 5）。
 * <p>
 * 在 IDE 中直接右键运行本类，或使用 mvn test。
 */
class ShoppingCartTest {
    private final Apple apple = new Apple();
    private final Strawberry strawberry = new Strawberry();
    private final Mango mango = new Mango();

    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "期望 " + expected + " 但实际为 " + actual);
    }

    /** 题目一测试,苹果8斤，草莓8斤，苹果8元/斤，草莓 13 元/斤，期望值168块 */
    @Test
     void  topic1_1(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("8"), false)
                .addItem(strawberry, new BigDecimal("8"), false)
                .total();
        assertAmount("168", total);
    }

    /** 题目一测试,苹果10斤，草莓0斤，苹果8元/斤，草莓 13 元/斤，期望值80块 */
    @Test
    void  topic1_2(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("8"), false)
                .addItem(strawberry, new BigDecimal("0"), false)
                .total();
        assertAmount("64", total);
    }

    /** 题目二测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤，期望值328块 */
    @Test
     void topic2_1(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("8"), false)
                .addItem(strawberry, new BigDecimal("8"), false)
                .addItem(mango, new BigDecimal("8"), false)
                .total();
        assertAmount("328", total);
    }

    /** 题目二测试,苹果0斤，草莓8斤，芒果10斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤，期望值304块 */
    @Test
    void topic2_2(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("0"), false)
                .addItem(strawberry, new BigDecimal("8"), false)
                .addItem(mango, new BigDecimal("10"), false)
                .total();
        assertAmount("304", total);
    }

    /** 题目三测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，期望值307.2块 */
    @Test
    void topic3_1(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("8"), false)
                .addItem(strawberry, new BigDecimal("8"), true)
                .addItem(mango, new BigDecimal("8"), false)
                .total();
        assertAmount("307.2", total);
    }

    /** 题目三测试,苹果0斤，草莓8斤，芒果0斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，期望值83.2块 */
    @Test
    void topic3_2(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("0"), false)
                .addItem(strawberry, new BigDecimal("8"), true)
                .addItem(mango, new BigDecimal("0"), false)
                .total();
        assertAmount("83.2", total);
    }

    /** 题目四测试,苹果8斤，草莓8斤，芒果8斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格307.2，期望值277.2块 */
    @Test
    void topic4(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("8"), false)
                .addItem(strawberry, new BigDecimal("8"), true)
                .addItem(mango, new BigDecimal("8"), false)
                .orderPromotion(true)
                .total();
        assertAmount("277.2", total);
    }

    /** 题目四测试,苹果0斤，草莓2斤，芒果4斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格100.8，期望值90.8块 */
    @Test
    void topic4_2(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("0"), false)
                .addItem(strawberry, new BigDecimal("2"), true)
                .addItem(mango, new BigDecimal("4"), false)
                .orderPromotion(true)
                .total();
        assertAmount("90.8", total);
    }

    /** 题目四测试,苹果0斤，草莓2斤，芒果3斤。苹果8元/斤，草莓 13 元/斤，芒果 20 元/斤。草莓8折，满100减10，总价格80.8，期望值80.8块 */
    @Test
    void topic4_3(){
        BigDecimal total = new ShoppingCart()
                .addItem(apple, new BigDecimal("0"), false)
                .addItem(strawberry, new BigDecimal("2"), true)
                .addItem(mango, new BigDecimal("3"), false)
                .orderPromotion(true)
                .total();
        assertAmount("80.8", total);
    }
}
