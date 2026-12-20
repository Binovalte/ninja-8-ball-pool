package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.Jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.RUNTIME)
@Mx(allowedTargets = {EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.CONSTRUCTOR})
public @interface InterfaceC0698Jl {
    String expression();

    String[] imports() default {};
}
