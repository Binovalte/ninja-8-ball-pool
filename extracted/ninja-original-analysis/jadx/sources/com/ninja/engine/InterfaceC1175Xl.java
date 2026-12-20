package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.Xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC0523Dl
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
@Retention(RetentionPolicy.SOURCE)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.TYPEALIAS})
@InterfaceC5048qt(version = "1.2")
@Repeatable(OooO00o.class)
public @interface InterfaceC1175Xl {

    /* JADX INFO: renamed from: com.ninja.engine.Xl$OooO00o */
    @Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
    @InterfaceC0556El
    @InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.TYPEALIAS})
    public @interface OooO00o {
        InterfaceC1175Xl[] value();
    }

    int errorCode() default -1;

    EnumC3499oOO0OO0 level() default EnumC3499oOO0OO0.ERROR;

    String message() default "";

    String version();

    EnumC1214Yl versionKind() default EnumC1214Yl.LANGUAGE_VERSION;
}
