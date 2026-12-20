package com.ninja.engine;

import android.os.Looper;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o000ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2349o000ooO implements InterfaceC4935p0 {
    @Override // com.ninja.engine.InterfaceC4935p0
    @InterfaceC1993ka
    public String OooO00o() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // com.ninja.engine.InterfaceC4935p0
    @InterfaceC1993ka
    public AbstractC2157n0 OooO0O0(@InterfaceC1993ka List<? extends InterfaceC4935p0> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C4414ooO00O0O(C4416ooO00Ooo.OooO0Oo(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // com.ninja.engine.InterfaceC4935p0
    public int OooO0OO() {
        return C3768oOo00000.OooOO0;
    }
}
