package org.kejie.chain.validation;

import org.kejie.chain.annotation.Length;
import org.kejie.chain.annotation.Max;
import org.kejie.chain.annotation.Min;
import org.kejie.chain.exception.ValidatorException;

import javax.management.MBeanNotificationInfo;
import java.lang.reflect.Field;

/**
 * @author guokejie
 * @description TODO
 * @Date 2025/8/14 10:35
 */
public class Validator {

    /**
     * @param bean 需要校验的类
     * @throws Exception
     */
    public void validate(Object bean) throws Exception {
        Class<?> beanClass = bean.getClass();
        // 获取该类的所有属性
        for (Field field : beanClass.getDeclaredFields()) {
            field.setAccessible(true);
            ValidatorChain chain = buildValidateChain(field);
            chain.validate(field.get(bean));
        }
    }

    /**
     * 组链
     *
     * @param field 字段
     * @return
     */
    private ValidatorChain buildValidateChain(Field field) {
        // 一个字段可能有多个校验，所以将该字段上的注解组成一个链
        ValidatorChain chain = new ValidatorChain();
        Max max = field.getAnnotation(Max.class);
        if (max != null) {
            chain.addLastHandler(new MaxValidatorHandler(max.value()));
        }
        Min min = field.getAnnotation(Min.class);
        if (min != null) {
            chain.addLastHandler(new MinValidatorHandler(min.value()));
        }
        Length length = field.getAnnotation(Length.class);
        if (length != null) {
            chain.addLastHandler(new LengthValidatorHandler(length.value()));
        }
        return chain;
    }
}
