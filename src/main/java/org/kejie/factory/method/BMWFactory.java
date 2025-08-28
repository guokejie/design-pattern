package org.kejie.factory.method;

import org.kejie.factory.simple.BMW;
import org.kejie.factory.simple.Car;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 15:55
 */
public class BMWFactory implements CarFactory {
    @Override
    public Car budACar() {
        System.out.println("生产BMW");
        return new BMW();
    }
}
