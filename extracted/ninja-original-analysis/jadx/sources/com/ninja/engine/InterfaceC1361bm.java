package com.ninja.engine;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC0523Dl
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@N7
@InterfaceC1708gn(EnumC2404o00OO0.BINARY)
@Retention(RetentionPolicy.CLASS)
@Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.FILE})
@Documented
@Repeatable(OooO00o.class)
public @interface InterfaceC1361bm {

    /* JADX INFO: renamed from: com.ninja.engine.bm$OooO00o */
    @Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
    @InterfaceC0556El
    @InterfaceC1708gn(EnumC2404o00OO0.BINARY)
    @Retention(RetentionPolicy.CLASS)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.ANNOTATION_CLASS, EnumC2409o00OO0O0.CLASS, EnumC2409o00OO0O0.FUNCTION, EnumC2409o00OO0O0.PROPERTY_GETTER, EnumC2409o00OO0O0.PROPERTY_SETTER, EnumC2409o00OO0O0.CONSTRUCTOR, EnumC2409o00OO0O0.FIELD, EnumC2409o00OO0O0.FILE})
    public @interface OooO00o {
        InterfaceC1361bm[] value();
    }

    int extension();

    int version();
}
