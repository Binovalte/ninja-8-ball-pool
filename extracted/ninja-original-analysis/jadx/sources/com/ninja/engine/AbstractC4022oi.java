package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4022oi extends AbstractC2876o0o000O implements InterfaceC4867ooooO00o {
    public final boolean OooOoO;

    public AbstractC4022oi() {
        this.OooOoO = false;
    }

    @Override // com.ninja.engine.InterfaceC4867ooooO00o
    @InterfaceC5048qt(version = "1.1")
    public boolean OooOOO() {
        return o0OO00O().OooOOO();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4022oi) {
            AbstractC4022oi abstractC4022oi = (AbstractC4022oi) obj;
            return o0Oo0oo().equals(abstractC4022oi.o0Oo0oo()) && getName().equals(abstractC4022oi.getName()) && oo0o0Oo().equals(abstractC4022oi.oo0o0Oo()) && C4897ooooo0.OooO0oO(o0OOO0o(), abstractC4022oi.o0OOO0o());
        }
        if (obj instanceof InterfaceC4867ooooO00o) {
            return obj.equals(o0ooOOo());
        }
        return false;
    }

    public int hashCode() {
        return (((o0Oo0oo().hashCode() * 31) + getName().hashCode()) * 31) + oo0o0Oo().hashCode();
    }

    @Override // com.ninja.engine.InterfaceC4867ooooO00o
    @InterfaceC5048qt(version = "1.1")
    public boolean o00ooo() {
        return o0OO00O().o00ooo();
    }

    @Override // com.ninja.engine.AbstractC2876o0o000O
    @InterfaceC5048qt(version = "1.1")
    /* JADX INFO: renamed from: o0O0O00, reason: merged with bridge method [inline-methods] */
    public InterfaceC4867ooooO00o o0OO00O() {
        if (this.OooOoO) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        return (InterfaceC4867ooooO00o) super.o0OO00O();
    }

    @Override // com.ninja.engine.AbstractC2876o0o000O
    public InterfaceC4847oooo0OOo o0ooOOo() {
        return this.OooOoO ? this : super.o0ooOOo();
    }

    public String toString() {
        InterfaceC4847oooo0OOo interfaceC4847oooo0OOoO0ooOOo = o0ooOOo();
        if (interfaceC4847oooo0OOoO0ooOOo != this) {
            return interfaceC4847oooo0OOoO0ooOOo.toString();
        }
        return "property " + getName() + C1906jl.OooO0O0;
    }

    @InterfaceC5048qt(version = "1.1")
    public AbstractC4022oi(Object obj) {
        super(obj);
        this.OooOoO = false;
    }

    @InterfaceC5048qt(version = "1.4")
    public AbstractC4022oi(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.OooOoO = (i & 2) == 2;
    }
}
