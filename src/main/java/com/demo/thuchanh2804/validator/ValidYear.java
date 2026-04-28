package com.demo.thuchanh2804.validator;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidYearValidator.class)
@Documented
public @interface ValidYear {
    String message() default "Năm xuất bản phải từ 1990 - nay ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
