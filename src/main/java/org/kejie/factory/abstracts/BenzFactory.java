package org.kejie.factory.abstracts;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 16:12
 */
public class BenzFactory implements AbstractCarFactory {
    @Override
    public CClassCar buildCClassCar() {
        System.out.println("生产奔驰C级车");
        return new BenzC();

    }

    @Override
    public BClassCar buildBClassCar() {
        System.out.println("生产奔驰B级车");
        return new BenzB();
    }
}
