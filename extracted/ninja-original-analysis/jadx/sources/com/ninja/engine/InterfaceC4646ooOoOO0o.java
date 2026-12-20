package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
@Retention(RetentionPolicy.SOURCE)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS})
public @interface InterfaceC4646ooOoOO0o {
    boolean flag() default false;

    boolean open() default false;

    int[] value() default {};
}
