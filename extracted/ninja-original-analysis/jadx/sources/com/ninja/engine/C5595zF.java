package com.ninja.engine;

import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.zF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5595zF<K, A> extends o0OO00OO<K, A> {
    public final C2084m<A> OooO;
    public final A OooOO0;

    public C5595zF(F<A> f) {
        this(f, null);
    }

    @Override // com.ninja.engine.o0OO00OO
    public A OooO(O0<K> o0, float f) {
        return OooO0oo();
    }

    @Override // com.ninja.engine.o0OO00OO
    public float OooO0OO() {
        return 1.0f;
    }

    @Override // com.ninja.engine.o0OO00OO
    public A OooO0oo() {
        F<A> f = this.OooO0o0;
        A a = this.OooOO0;
        return f.OooO0O0(0.0f, 0.0f, a, a, OooO0o(), OooO0o(), OooO0o());
    }

    @Override // com.ninja.engine.o0OO00OO
    public void OooOO0O() {
        if (this.OooO0o0 != null) {
            super.OooOO0O();
        }
    }

    @Override // com.ninja.engine.o0OO00OO
    public void OooOOO0(float f) {
        this.OooO0Oo = f;
    }

    public C5595zF(F<A> f, @InterfaceC0711Ka A a) {
        super(Collections.emptyList());
        this.OooO = new C2084m<>();
        OooOOO(f);
        this.OooOO0 = a;
    }
}
