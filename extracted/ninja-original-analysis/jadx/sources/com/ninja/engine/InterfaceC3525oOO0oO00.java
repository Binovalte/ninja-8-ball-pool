package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@N7
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Documented
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.VALUE_PARAMETER, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.LOCAL_VARIABLE, EnumC2409o00OO0O0.ANNOTATION_CLASS})
public @interface InterfaceC3525oOO0oO00 {

    @InterfaceC1993ka
    public static final OooO00o OooO0OO = OooO00o.OooO00o;
    public static final int OooO0Oo = 0;
    public static final int OooO0o = 2;
    public static final int OooO0o0 = 1;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oO00$OooO00o */
    public static final class OooO00o {
        public static final /* synthetic */ OooO00o OooO00o = new OooO00o();
        public static final int OooO0O0 = 0;
        public static final int OooO0OO = 1;
        public static final int OooO0Oo = 2;
    }

    int unit() default 1;
}
