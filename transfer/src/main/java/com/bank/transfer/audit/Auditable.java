package com.bank.transfer.audit;

import java.lang.annotation.*;


@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Auditable {
    String entityType() default "";

    String operation() default "";

    int entityParameterIndex() default 0;
}
