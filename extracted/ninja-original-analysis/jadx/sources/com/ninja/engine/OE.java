package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE})
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@InterfaceC3495oOO0O0o(message = "This annotation has been replaced by `@OptIn`", replaceWith = @InterfaceC0661Il(expression = "OptIn", imports = {"androidx.annotation.OptIn"}))
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.LOCAL_VARIABLE, EnumC2409o00OO0O0.VALUE_PARAMETER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.FILE, EnumC2409o00OO0O0.TYPEALIAS})
public @interface OE {
    Class<? extends Annotation>[] markerClass();
}
