package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.RUNTIME)
@InterfaceC5048qt(version = "1.3")
@Retention(RetentionPolicy.RUNTIME)
@Mx(allowedTargets = {EnumC2409o00OO0O0.CLASS})
public @interface InterfaceC5145s6 {
    @InterfaceC4821oooOooO0(name = "bv")
    int[] bv() default {1, 0, 3};

    @InterfaceC4821oooOooO0(name = "d1")
    String[] d1() default {};

    @InterfaceC4821oooOooO0(name = "d2")
    String[] d2() default {};

    @InterfaceC4821oooOooO0(name = "k")
    int k() default 1;

    @InterfaceC4821oooOooO0(name = "mv")
    int[] mv() default {};

    @InterfaceC4821oooOooO0(name = "pn")
    String pn() default "";

    @InterfaceC4821oooOooO0(name = "xi")
    int xi() default 0;

    @InterfaceC4821oooOooO0(name = "xs")
    String xs() default "";

    /* JADX INFO: renamed from: com.ninja.engine.s6$OooO00o */
    public static final class OooO00o {
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "Bytecode version had no significant use in Kotlin metadata and it will be removed in a future version.")
        public static /* synthetic */ void OooO00o() {
        }

        @InterfaceC5048qt(version = "1.2")
        public static /* synthetic */ void OooO0O0() {
        }

        @InterfaceC5048qt(version = "1.1")
        public static /* synthetic */ void OooO0OO() {
        }
    }
}
