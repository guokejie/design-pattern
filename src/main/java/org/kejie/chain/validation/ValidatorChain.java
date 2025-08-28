package org.kejie.chain.validation;

import org.kejie.chain.exception.ValidatorException;

import java.util.ArrayList;
import java.util.List;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:53
 */
public class ValidatorChain {

    private final List<ValidatorHandler> handlers = new ArrayList<>();

    public void validate(Object value) throws ValidatorException {
        for (ValidatorHandler handler : handlers) {
            handler.validate(value);
        }
    }

    public void addLastHandler(ValidatorHandler handler) {
        handlers.add(handler);
    }
}
