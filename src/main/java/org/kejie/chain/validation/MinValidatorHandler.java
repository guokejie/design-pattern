package org.kejie.chain.validation;

import org.kejie.chain.exception.ValidatorException;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:44
 */
public class MinValidatorHandler implements ValidatorHandler {
    private final int min;

    public MinValidatorHandler(int min) {
        this.min = min;
    }

    @Override
    public void validate(Object value) throws ValidatorException {
        if (value instanceof Integer intValue) {
            if (intValue < min){
                throw new ValidatorException("你的值是" + intValue + "不能大于" + min);
            }
        }
    }
}
