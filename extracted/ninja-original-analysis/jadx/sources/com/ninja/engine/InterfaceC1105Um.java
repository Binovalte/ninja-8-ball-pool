package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.Um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@N7
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Documented
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.FILE})
public @interface InterfaceC1105Um {

    /* JADX INFO: renamed from: com.ninja.engine.Um$OooO00o */
    public enum OooO00o {
        LIBRARY,
        LIBRARY_GROUP,
        LIBRARY_GROUP_PREFIX,
        GROUP_ID,
        TESTS,
        SUBCLASSES
    }

    OooO00o[] value();
}
