package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
@Retention(RetentionPolicy.SOURCE)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.TYPE_PARAMETER, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.LOCAL_VARIABLE, EnumC2409o00OO0O0.VALUE_PARAMETER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.TYPE, EnumC2409o00OO0O0.EXPRESSION, EnumC2409o00OO0O0.FILE, EnumC2409o00OO0O0.TYPEALIAS})
public @interface Uw {
    String[] names();
}
