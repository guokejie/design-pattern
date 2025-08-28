package org.kejie.factory.simple;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 15:45
 */
public class CarFactory {
    public static Car getCar(String brandName) {
        if ("BMW".equals(brandName)) {
            return new BMW();
        } else if ("Audi".equals(brandName)) {
            return new Audi();
        } else if ("Benz".equals(brandName)) {
            return new Benz();
        }
        return null;
    }
}
