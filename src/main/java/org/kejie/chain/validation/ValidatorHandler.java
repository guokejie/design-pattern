package org.kejie.chain.validation;

import org.kejie.chain.exception.ValidatorException;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:40
 */
public interface ValidatorHandler {

    void validate(Object value) throws ValidatorException;
}
