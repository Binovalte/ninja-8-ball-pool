package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.METHOD, ElementType.PACKAGE, ElementType.TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.LOCAL_VARIABLE, EnumC2409o00OO0O0.VALUE_PARAMETER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.FILE, EnumC2409o00OO0O0.TYPEALIAS})
public @interface InterfaceC5173sc {
    Class<? extends Annotation>[] markerClass();
}
