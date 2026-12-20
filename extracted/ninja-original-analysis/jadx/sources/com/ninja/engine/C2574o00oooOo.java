package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o00oooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2574o00oooOo<T> {

    @InterfaceC1993ka
    public Object[] OooO00o = new Object[16];
    public int OooO0O0;
    public int OooO0OO;

    public final void OooO00o(@InterfaceC1993ka T t) {
        Object[] objArr = this.OooO00o;
        int i = this.OooO0OO;
        objArr[i] = t;
        int length = (objArr.length - 1) & (i + 1);
        this.OooO0OO = length;
        if (length == this.OooO0O0) {
            OooO0OO();
        }
    }

    public final void OooO0O0() {
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO00o = new Object[this.OooO00o.length];
    }

    public final void OooO0OO() {
        Object[] objArr = this.OooO00o;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        C2602o0O000o0.o00000Oo(objArr, objArr2, 0, this.OooO0O0, 0, 10, null);
        Object[] objArr3 = this.OooO00o;
        int length2 = objArr3.length;
        int i = this.OooO0O0;
        C2602o0O000o0.o00000Oo(objArr3, objArr2, length2 - i, 0, i, 4, null);
        this.OooO00o = objArr2;
        this.OooO0O0 = 0;
        this.OooO0OO = length;
    }

    public final boolean OooO0Oo() {
        return this.OooO0O0 == this.OooO0OO;
    }

    @InterfaceC0687Ja
    public final T OooO0o0() {
        int i = this.OooO0O0;
        if (i == this.OooO0OO) {
            return null;
        }
        Object[] objArr = this.OooO00o;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.OooO0O0 = (i + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
