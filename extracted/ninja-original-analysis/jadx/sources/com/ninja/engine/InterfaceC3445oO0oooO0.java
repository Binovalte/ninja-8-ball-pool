package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.oO0oooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE})
@InterfaceC5048qt(version = "1.3")
@Retention(RetentionPolicy.RUNTIME)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS})
public @interface InterfaceC3445oO0oooO0 {
    @InterfaceC4821oooOooO0(name = "c")
    String c() default "";

    @InterfaceC4821oooOooO0(name = "f")
    String f() default "";

    @InterfaceC4821oooOooO0(name = "i")
    int[] i() default {};

    @InterfaceC4821oooOooO0(name = "l")
    int[] l() default {};

    @InterfaceC4821oooOooO0(name = C1824id.OooO0O0)
    String m() default "";

    @InterfaceC4821oooOooO0(name = "n")
    String[] n() default {};

    @InterfaceC4821oooOooO0(name = "s")
    String[] s() default {};

    @InterfaceC4821oooOooO0(name = "v")
    int v() default 1;
}
