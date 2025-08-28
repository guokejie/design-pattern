package org.kejie.factory.method;

import org.kejie.factory.simple.Benz;
import org.kejie.factory.simple.Car;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 15:55
 */
public class BenzFactory implements CarFactory{
    @Override
    public Car budACar() {
        System.out.println("生产Benz");
        return new Benz();
    }
}
