package org.kejie.chain.validation;

import org.kejie.chain.exception.ValidatorException;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:41
 */
public class MaxValidatorHandler implements ValidatorHandler {

    private final int max;

    public MaxValidatorHandler(int max) {
        this.max = max;
    }

    @Override
    public void validate(Object value) {
        if (value instanceof Integer intValue) {
            if (intValue > max) {
                throw new ValidatorException("你的值是" + intValue + "不能大于" + max);
            }
        }

    }
}
