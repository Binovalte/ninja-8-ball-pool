package com.ninja.engine;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public class Q extends J<InterfaceC4889ooooOoO, InterfaceC5371vm<?>> implements T5 {
    public T5.OooO00o OooO0o0;

    public Q(long j) {
        super(j);
    }

    @Override // com.ninja.engine.T5
    @SuppressLint({"InlinedApi"})
    public void OooO00o(int i) {
        if (i >= 40) {
            OooO0O0();
        } else if (i >= 20 || i == 15) {
            OooOOo0(OooO0o0() / 2);
        }
    }

    @Override // com.ninja.engine.T5
    @InterfaceC0711Ka
    public /* bridge */ /* synthetic */ InterfaceC5371vm OooO0o(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO, @InterfaceC0711Ka InterfaceC5371vm interfaceC5371vm) {
        return (InterfaceC5371vm) super.OooOOOO(interfaceC4889ooooOoO, interfaceC5371vm);
    }

    @Override // com.ninja.engine.T5
    public void OooO0oO(@InterfaceC1485da T5.OooO00o oooO00o) {
        this.OooO0o0 = oooO00o;
    }

    @Override // com.ninja.engine.T5
    @InterfaceC0711Ka
    public /* bridge */ /* synthetic */ InterfaceC5371vm OooO0oo(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        return (InterfaceC5371vm) super.OooOOOo(interfaceC4889ooooOoO);
    }

    @Override // com.ninja.engine.J
    /* JADX INFO: renamed from: OooOOo, reason: merged with bridge method [inline-methods] */
    public int OooOOO0(@InterfaceC0711Ka InterfaceC5371vm<?> interfaceC5371vm) {
        return interfaceC5371vm == null ? super.OooOOO0(null) : interfaceC5371vm.OooO0O0();
    }

    @Override // com.ninja.engine.J
    /* JADX INFO: renamed from: OooOOoo, reason: merged with bridge method [inline-methods] */
    public void OooOOO(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO, @InterfaceC0711Ka InterfaceC5371vm<?> interfaceC5371vm) {
        T5.OooO00o oooO00o = this.OooO0o0;
        if (oooO00o == null || interfaceC5371vm == null) {
            return;
        }
        oooO00o.OooO0O0(interfaceC5371vm);
    }
}
