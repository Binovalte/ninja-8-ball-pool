package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3936oOoo0ooO {
    public final Field OooO00o;

    public C3936oOoo0ooO(Field field) {
        OooO00o.OooO0O0(field);
        this.OooO00o = field;
    }

    public boolean OooO() {
        return this.OooO00o.isSynthetic();
    }

    public Object OooO00o(Object obj) throws IllegalAccessException {
        return this.OooO00o.get(obj);
    }

    public <T extends Annotation> T OooO0O0(Class<T> cls) {
        return (T) this.OooO00o.getAnnotation(cls);
    }

    public Collection<Annotation> OooO0OO() {
        return Arrays.asList(this.OooO00o.getAnnotations());
    }

    public Class<?> OooO0Oo() {
        return this.OooO00o.getType();
    }

    public Class<?> OooO0o() {
        return this.OooO00o.getDeclaringClass();
    }

    public Type OooO0o0() {
        return this.OooO00o.getGenericType();
    }

    public String OooO0oO() {
        return this.OooO00o.getName();
    }

    public boolean OooO0oo(int i) {
        return (i & this.OooO00o.getModifiers()) != 0;
    }
}
