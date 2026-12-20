package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.oo0OoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.7")
public class C4279oo0OoOO0 extends C4259oo0OOoo0 implements Serializable {
    public final Class OooOoo0;

    public C4279oo0OoOO0(Class cls) {
        super(1);
        this.OooOoo0 = cls;
    }

    @Override // com.ninja.engine.C4259oo0OOoo0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4279oo0OoOO0) {
            return this.OooOoo0.equals(((C4279oo0OoOO0) obj).OooOoo0);
        }
        return false;
    }

    @Override // com.ninja.engine.C4259oo0OOoo0
    public int hashCode() {
        return this.OooOoo0.hashCode();
    }

    @Override // com.ninja.engine.C4259oo0OOoo0, com.ninja.engine.AbstractC2876o0o000O
    /* JADX INFO: renamed from: o0O0O00 */
    public InterfaceC4853oooo0o0 o0OO00O() {
        throw new UnsupportedOperationException("Functional interface constructor does not support reflection");
    }

    @Override // com.ninja.engine.C4259oo0OOoo0
    public String toString() {
        return "fun interface " + this.OooOoo0.getName();
    }
}
