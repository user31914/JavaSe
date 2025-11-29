package com.coder;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Anno6 {
    String className();
    String field();
    String value();

}
