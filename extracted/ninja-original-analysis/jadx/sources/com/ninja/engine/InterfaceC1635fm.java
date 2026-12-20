package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@N7
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Documented
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.VALUE_PARAMETER})
public @interface InterfaceC1635fm {

    /* JADX INFO: renamed from: com.ninja.engine.fm$OooO00o */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.VALUE_PARAMETER})
    public @interface OooO00o {
        InterfaceC1635fm value() default @InterfaceC1635fm;
    }

    /* JADX INFO: renamed from: com.ninja.engine.fm$OooO0O0 */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.VALUE_PARAMETER})
    public @interface OooO0O0 {
        InterfaceC1635fm value() default @InterfaceC1635fm;
    }

    String[] allOf() default {};

    String[] anyOf() default {};

    boolean conditional() default false;

    String value() default "";
}
