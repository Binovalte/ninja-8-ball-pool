package com.ninja.engine;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.oOoOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE})
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@InterfaceC3495oOO0O0o(message = "This annotation has been replaced by `@RequiresOptIn`", replaceWith = @InterfaceC0661Il(expression = "RequiresOptIn", imports = {"androidx.annotation.RequiresOptIn"}))
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS})
public @interface InterfaceC3869oOoOo00 {

    /* JADX INFO: renamed from: com.ninja.engine.oOoOo00$OooO00o */
    public enum OooO00o {
        WARNING,
        ERROR
    }

    OooO00o level() default OooO00o.ERROR;
}
