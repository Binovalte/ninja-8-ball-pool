package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@N7
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.TYPEALIAS})
public @interface InterfaceC3495oOO0O0o {
    EnumC3499oOO0OO0 level() default EnumC3499oOO0OO0.WARNING;

    String message();

    InterfaceC0661Il replaceWith() default @InterfaceC0661Il(expression = "", imports = {});
}
