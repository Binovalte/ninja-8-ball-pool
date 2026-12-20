package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.oo000oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface InterfaceC4068oo000oOo {

    @InterfaceC1410ca
    public static final String OooO = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    @InterfaceC1410ca
    public static final String OooO0oO = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    @InterfaceC1410ca
    public static final String OooO0oo = "this";

    @InterfaceC1410ca
    public static final String OooOO0 = "The return value of this method";

    @InterfaceC1410ca
    public static final String OooOO0O = "this";

    String source() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    boolean sourceIsContainer() default false;

    String target() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    boolean targetIsContainer() default false;
}
