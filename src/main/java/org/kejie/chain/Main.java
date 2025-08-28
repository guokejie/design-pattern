package org.kejie.chain;

import org.kejie.chain.validation.Validator;
import org.kejie.chain.validation.ValidatorHandler;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:58
 */
public class Main {
    public static void main(String[] args) throws Exception {
        User user = new User("tom", 18);
        Validator validator = new Validator();
        validator.validate(user);
    }
}
