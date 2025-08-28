package org.kejie.chain;

import org.kejie.chain.annotation.Length;
import org.kejie.chain.annotation.Max;
import org.kejie.chain.annotation.Min;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:30
 */
public class User {

    @Length(4)
    private final String name;
    @Min(1)
    @Max(100)
    private final Integer age;

    public User(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }
}
