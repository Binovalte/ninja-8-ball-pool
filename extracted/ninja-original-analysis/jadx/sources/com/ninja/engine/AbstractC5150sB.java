package com.ninja.engine;

import com.ninja.engine.AbstractC5150sB;

/* JADX INFO: renamed from: com.ninja.engine.sB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5150sB<CHILD extends AbstractC5150sB<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    public InterfaceC2037lB<? super TranscodeType> OooOOoo = X9.OooO0OO();

    @InterfaceC1485da
    public final CHILD OooO(@InterfaceC1485da InterfaceC2037lB<? super TranscodeType> interfaceC2037lB) {
        this.OooOOoo = (InterfaceC2037lB) C1760hh.OooO0o0(interfaceC2037lB);
        return (CHILD) OooO0o();
    }

    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @InterfaceC1485da
    public final CHILD OooO0Oo() {
        return (CHILD) OooO(X9.OooO0OO());
    }

    public final InterfaceC2037lB<? super TranscodeType> OooO0o0() {
        return this.OooOOoo;
    }

    @InterfaceC1485da
    public final CHILD OooO0oO(int i) {
        return (CHILD) OooO(new C1670gG(i));
    }

    @InterfaceC1485da
    public final CHILD OooOO0(@InterfaceC1485da XG.OooO00o oooO00o) {
        return (CHILD) OooO(new QG(oooO00o));
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC5150sB) {
            return C1465dF.OooO0o0(this.OooOOoo, ((AbstractC5150sB) obj).OooOOoo);
        }
        return false;
    }

    public int hashCode() {
        InterfaceC2037lB<? super TranscodeType> interfaceC2037lB = this.OooOOoo;
        if (interfaceC2037lB != null) {
            return interfaceC2037lB.hashCode();
        }
        return 0;
    }

    public final CHILD OooO0o() {
        return this;
    }
}
