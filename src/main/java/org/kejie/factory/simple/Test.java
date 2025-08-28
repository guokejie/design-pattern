package org.kejie.factory.simple;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 15:45
 */
public class Test {
    public static void main(String[] args) {
        Car car = CarFactory.getCar("BMW");
        if (null != car) {
            car.showTheBrand();
        } else {
            System.out.println("该车不存在");
        }
    }
}
