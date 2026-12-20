package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.o0O00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
public @interface InterfaceC2618o0O00o00 {

    /* JADX INFO: renamed from: com.ninja.engine.o0O00o00$OooO00o */
    @Target({})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
        int mask() default 0;

        @InterfaceC1485da
        String name();

        int value();
    }

    @InterfaceC1485da
    OooO00o[] intMapping() default {};

    @InterfaceC1485da
    String value();
}
