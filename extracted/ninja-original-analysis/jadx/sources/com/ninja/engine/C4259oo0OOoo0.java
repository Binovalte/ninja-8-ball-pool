package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0OOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4259oo0OOoo0 extends AbstractC2876o0o000O implements InterfaceC4250oo0OOo, InterfaceC4853oooo0o0 {
    public final int OooOoO;

    @InterfaceC5048qt(version = "1.4")
    public final int OooOoOO;

    public C4259oo0OOoo0(int i) {
        this(i, AbstractC2876o0o000O.OooOoO0, null, null, null, 0);
    }

    @Override // com.ninja.engine.InterfaceC4250oo0OOo
    public int OooO0o() {
        return this.OooOoO;
    }

    @Override // com.ninja.engine.AbstractC2876o0o000O, com.ninja.engine.InterfaceC4847oooo0OOo
    @InterfaceC5048qt(version = "1.1")
    public boolean OooOO0() {
        return o0OO00O().OooOO0();
    }

    @Override // com.ninja.engine.InterfaceC4853oooo0o0
    @InterfaceC5048qt(version = "1.1")
    public boolean OooOOo() {
        return o0OO00O().OooOOo();
    }

    @Override // com.ninja.engine.InterfaceC4853oooo0o0
    @InterfaceC5048qt(version = "1.1")
    public boolean Oooo00o() {
        return o0OO00O().Oooo00o();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4259oo0OOoo0) {
            C4259oo0OOoo0 c4259oo0OOoo0 = (C4259oo0OOoo0) obj;
            return getName().equals(c4259oo0OOoo0.getName()) && oo0o0Oo().equals(c4259oo0OOoo0.oo0o0Oo()) && this.OooOoOO == c4259oo0OOoo0.OooOoOO && this.OooOoO == c4259oo0OOoo0.OooOoO && C4897ooooo0.OooO0oO(o0OOO0o(), c4259oo0OOoo0.o0OOO0o()) && C4897ooooo0.OooO0oO(o0Oo0oo(), c4259oo0OOoo0.o0Oo0oo());
        }
        if (obj instanceof InterfaceC4853oooo0o0) {
            return obj.equals(o0ooOOo());
        }
        return false;
    }

    public int hashCode() {
        return (((o0Oo0oo() == null ? 0 : o0Oo0oo().hashCode() * 31) + getName().hashCode()) * 31) + oo0o0Oo().hashCode();
    }

    @Override // com.ninja.engine.InterfaceC4853oooo0o0
    @InterfaceC5048qt(version = "1.1")
    public boolean o00Oo0() {
        return o0OO00O().o00Oo0();
    }

    @Override // com.ninja.engine.InterfaceC4853oooo0o0
    @InterfaceC5048qt(version = "1.1")
    public boolean o00oO0o() {
        return o0OO00O().o00oO0o();
    }

    @Override // com.ninja.engine.AbstractC2876o0o000O
    @InterfaceC5048qt(version = "1.1")
    /* JADX INFO: renamed from: o0O0O00, reason: merged with bridge method [inline-methods] */
    public InterfaceC4853oooo0o0 o0OO00O() {
        return (InterfaceC4853oooo0o0) super.o0OO00O();
    }

    @Override // com.ninja.engine.AbstractC2876o0o000O
    @InterfaceC5048qt(version = "1.1")
    public InterfaceC4847oooo0OOo o0ooOoO() {
        return C1906jl.OooO0OO(this);
    }

    public String toString() {
        InterfaceC4847oooo0OOo interfaceC4847oooo0OOoO0ooOOo = o0ooOOo();
        if (interfaceC4847oooo0OOoO0ooOOo != this) {
            return interfaceC4847oooo0OOoO0ooOOo.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + C1906jl.OooO0O0;
    }

    @InterfaceC5048qt(version = "1.1")
    public C4259oo0OOoo0(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    @InterfaceC5048qt(version = "1.4")
    public C4259oo0OOoo0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.OooOoO = i;
        this.OooOoOO = i2 >> 1;
    }
}
