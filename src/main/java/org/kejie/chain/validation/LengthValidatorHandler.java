package org.kejie.chain.validation;

import org.kejie.chain.exception.ValidatorException;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:44
 */
public class LengthValidatorHandler implements ValidatorHandler {
    private final int length;

    public LengthValidatorHandler(int length) {
        this.length = length;
    }

    @Override
    public void validate(Object value) throws ValidatorException {
        if (value instanceof String stringValue) {
            if (stringValue.length() != length) {
                throw new ValidatorException("你的字符串长度是" + stringValue.length() + "，应该是" + length);
            }
        }
    }
}
