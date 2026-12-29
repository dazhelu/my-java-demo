package main;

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

public class Main {
    private static Map<String, BigDecimal> PRICE_LIST= new HashMap<>();
    private static Map<String, BigDecimal> DISCOUNT_LIST= new HashMap<>();
    private static Map<BigDecimal, BigDecimal> FULL_DISCOUNT_LIST = new HashMap<>();
    private final static FruitCalculationUtil fruitCalculationUtil;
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

    public static void main(String[] str){
        System.out.println("价格为" + topic1());
        System.out.println("价格为" + topic2());
        System.out.println("价格为" + topic3());
        System.out.println("价格为" + topic4());
    }


    private static BigDecimal topic1(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple();
        apple.setName("apple");
        apple.setDiscount(new BigDecimal("1"));
        apple.setPrice(PRICE_LIST.get("apple"));
        apple.setWeight(new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry();
        strawberry.setName("strawberry");
        strawberry.setDiscount(new BigDecimal("1"));
        strawberry.setPrice(PRICE_LIST.get("strawberry"));
        strawberry.setWeight(new BigDecimal("8"));
        fruits.add(strawberry);
        return fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
    }

    private static BigDecimal topic2(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple();
        apple.setName("apple");
        apple.setDiscount(new BigDecimal("1"));
        apple.setPrice(PRICE_LIST.get("apple"));
        apple.setWeight(new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry();
        strawberry.setName("strawberry");
        strawberry.setDiscount(new BigDecimal("1"));
        strawberry.setPrice(PRICE_LIST.get("strawberry"));
        strawberry.setWeight(new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango();
        mango.setName("mango");
        mango.setDiscount(new BigDecimal("1"));
        mango.setPrice(PRICE_LIST.get("mango"));
        mango.setWeight(new BigDecimal("8"));
        fruits.add(mango);
        return fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
    }

    private static BigDecimal topic3(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple();
        apple.setName("apple");
        apple.setDiscount(DISCOUNT_LIST.get("apple"));
        apple.setPrice(PRICE_LIST.get("apple"));
        apple.setWeight(new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry();
        strawberry.setName("strawberry");
        strawberry.setDiscount(DISCOUNT_LIST.get("strawberry"));
        strawberry.setPrice(PRICE_LIST.get("strawberry"));
        strawberry.setWeight(new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango();
        mango.setName("mango");
        mango.setDiscount(DISCOUNT_LIST.get("mango"));
        mango.setPrice(PRICE_LIST.get("mango"));
        mango.setWeight(new BigDecimal("8"));
        fruits.add(mango);
        return fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
    }

    private static BigDecimal topic4(){
        List<Fruit> fruits = new ArrayList<>();
        Apple apple = new Apple();
        apple.setName("apple");
        apple.setDiscount(new BigDecimal("1"));
        apple.setPrice(PRICE_LIST.get("apple"));
        apple.setWeight(new BigDecimal("8"));
        fruits.add(apple);
        Strawberry strawberry = new Strawberry();
        strawberry.setName("strawberry");
        strawberry.setDiscount(DISCOUNT_LIST.get("strawberry"));
        strawberry.setPrice(PRICE_LIST.get("strawberry"));
        strawberry.setWeight(new BigDecimal("8"));
        fruits.add(strawberry);
        Mango mango = new Mango();
        mango.setName("mango");
        mango.setDiscount(new BigDecimal("1"));
        mango.setPrice(PRICE_LIST.get("mango"));
        mango.setWeight(new BigDecimal("8"));
        fruits.add(mango);
        BigDecimal totalPrice = fruitCalculationUtil.CalculateTheTotalPriceOfFruits(fruits);
        return fruitCalculationUtil.priceAfterFullReduction(totalPrice, fruitCalculationUtil.calculateDiscount(FULL_DISCOUNT_LIST, totalPrice));
    }



}
