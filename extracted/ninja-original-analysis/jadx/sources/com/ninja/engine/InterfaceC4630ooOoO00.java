package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.ooOoO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Documented
public @interface InterfaceC4630ooOoO00 {
    String[] imports() default {};

    String replacement();

    String[] staticImports() default {};
}
