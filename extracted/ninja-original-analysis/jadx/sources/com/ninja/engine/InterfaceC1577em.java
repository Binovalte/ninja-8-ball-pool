package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@InterfaceC5048qt(version = "1.3")
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS})
public @interface InterfaceC1577em {

    /* JADX INFO: renamed from: com.ninja.engine.em$OooO00o */
    public enum OooO00o {
        WARNING,
        ERROR;

        public static final /* synthetic */ InterfaceC3804oOo0O000 OooOo0O = C3805oOo0O00O.OooO0OO(OooO0OO());

        @InterfaceC1993ka
        public static InterfaceC3804oOo0O000<OooO00o> OooO0Oo() {
            return OooOo0O;
        }
    }

    OooO00o level() default OooO00o.ERROR;

    String message() default "";
}
