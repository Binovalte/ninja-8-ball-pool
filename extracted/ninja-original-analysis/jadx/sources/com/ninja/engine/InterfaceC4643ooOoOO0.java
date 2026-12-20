package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
@InterfaceC3495oOO0O0o(message = "Replaced by the androidx.resourceinpsection package.")
@Retention(RetentionPolicy.SOURCE)
@Mx(allowedTargets = {EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER})
public @interface InterfaceC4643ooOoOO0 {

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOO0$OooO00o */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CLASS})
    public @interface OooO00o {
        String name();

        int value();
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOO0$OooO0O0 */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CLASS})
    public @interface OooO0O0 {
        int mask() default 0;

        String name();

        int target();
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOO0$OooO0OO */
    public enum OooO0OO {
        NONE,
        INFERRED,
        INT_ENUM,
        INT_FLAG,
        COLOR,
        GRAVITY,
        RESOURCE_ID
    }

    int attributeId() default 0;

    OooO00o[] enumMapping() default {};

    OooO0O0[] flagMapping() default {};

    boolean hasAttributeId() default true;

    String name() default "";

    OooO0OO valueType() default OooO0OO.INFERRED;
}
