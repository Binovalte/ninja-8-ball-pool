package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.fI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.TYPEALIAS})
public @interface InterfaceC1610fI {
    Class<? extends Annotation>[] markerClass();
}
