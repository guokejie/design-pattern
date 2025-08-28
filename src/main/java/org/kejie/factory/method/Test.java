package org.kejie.factory.method;

import org.kejie.factory.simple.Car;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 15:57
 */
public class Test {
    public static void main(String[] args) {
        BMWFactory carFactory = new BMWFactory();
        Car myCar = carFactory.budACar();
        myCar.showTheBrand();
    }
}
