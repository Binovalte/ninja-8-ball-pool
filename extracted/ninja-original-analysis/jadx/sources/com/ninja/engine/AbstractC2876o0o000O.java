package com.ninja.engine;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0o000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2876o0o000O implements InterfaceC4847oooo0OOo, Serializable {

    @InterfaceC5048qt(version = "1.1")
    public static final Object OooOoO0 = OooO00o.OooOOoo;
    public transient InterfaceC4847oooo0OOo OooOOoo;

    @InterfaceC5048qt(version = "1.4")
    public final boolean OooOo;

    @InterfaceC5048qt(version = "1.4")
    public final Class OooOo0;

    @InterfaceC5048qt(version = "1.1")
    public final Object OooOo00;

    @InterfaceC5048qt(version = "1.4")
    public final String OooOo0O;

    @InterfaceC5048qt(version = "1.4")
    public final String OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.o0o000O$OooO00o */
    @InterfaceC5048qt(version = "1.2")
    public static class OooO00o implements Serializable {
        public static final OooO00o OooOOoo = new OooO00o();

        public final Object OooO0O0() throws ObjectStreamException {
            return OooOOoo;
        }
    }

    public AbstractC2876o0o000O() {
        this(OooOoO0);
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public EnumC4875ooooOO OooO0OO() {
        return o0OO00O().OooO0OO();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public boolean OooO0Oo() {
        return o0OO00O().OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public List<InterfaceC4873ooooO0oO> OooO0o0() {
        return o0OO00O().OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public boolean OooO0oO() {
        return o0OO00O().OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.3")
    public boolean OooOO0() {
        return o0OO00O().OooOO0();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    public Object Oooo(Map map) {
        return o0OO00O().Oooo(map);
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    public List<InterfaceC4866ooooO00O> Oooo0O0() {
        return o0OO00O().Oooo0O0();
    }

    @Override // com.ninja.engine.InterfaceC4846oooo0OOO
    public List<Annotation> Oooooo0() {
        return o0OO00O().Oooooo0();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    public String getName() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public boolean isOpen() {
        return o0OO00O().isOpen();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    public InterfaceC4871ooooO0Oo o00O0O() {
        return o0OO00O().o00O0O();
    }

    @Override // com.ninja.engine.InterfaceC4847oooo0OOo
    public Object o00oO0O(Object... objArr) {
        return o0OO00O().o00oO0O(objArr);
    }

    @InterfaceC5048qt(version = "1.1")
    public InterfaceC4847oooo0OOo o0OO00O() {
        InterfaceC4847oooo0OOo interfaceC4847oooo0OOoO0ooOOo = o0ooOOo();
        if (interfaceC4847oooo0OOoO0ooOOo != this) {
            return interfaceC4847oooo0OOoO0ooOOo;
        }
        throw new O00000OO();
    }

    @InterfaceC5048qt(version = "1.1")
    public Object o0OOO0o() {
        return this.OooOo00;
    }

    public InterfaceC4854oooo0o00 o0Oo0oo() {
        Class cls = this.OooOo0;
        if (cls == null) {
            return null;
        }
        return this.OooOo ? C1906jl.OooO0oO(cls) : C1906jl.OooO0Oo(cls);
    }

    @InterfaceC5048qt(version = "1.1")
    public InterfaceC4847oooo0OOo o0ooOOo() {
        InterfaceC4847oooo0OOo interfaceC4847oooo0OOo = this.OooOOoo;
        if (interfaceC4847oooo0OOo != null) {
            return interfaceC4847oooo0OOo;
        }
        InterfaceC4847oooo0OOo interfaceC4847oooo0OOoO0ooOoO = o0ooOoO();
        this.OooOOoo = interfaceC4847oooo0OOoO0ooOoO;
        return interfaceC4847oooo0OOoO0ooOoO;
    }

    public abstract InterfaceC4847oooo0OOo o0ooOoO();

    public String oo0o0Oo() {
        return this.OooOo0o;
    }

    @InterfaceC5048qt(version = "1.1")
    public AbstractC2876o0o000O(Object obj) {
        this(obj, null, null, null, false);
    }

    @InterfaceC5048qt(version = "1.4")
    public AbstractC2876o0o000O(Object obj, Class cls, String str, String str2, boolean z) {
        this.OooOo00 = obj;
        this.OooOo0 = cls;
        this.OooOo0O = str;
        this.OooOo0o = str2;
        this.OooOo = z;
    }
}
