package org.kejie.factory.abstracts;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 16:27
 */
public class Test {
    public static void main(String[] args) {
        BMWFactory bmwFactory = new BMWFactory();
        BenzFactory benzFactory = new BenzFactory();

        benzFactory.buildBClassCar().showBrand();
        bmwFactory.buildCClassCar().showBrand();
    }
}
