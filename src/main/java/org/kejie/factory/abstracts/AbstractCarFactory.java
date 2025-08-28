package org.kejie.factory.abstracts;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/20 16:11
 */
public interface AbstractCarFactory {
    CClassCar buildCClassCar();

    BClassCar buildBClassCar();
}
