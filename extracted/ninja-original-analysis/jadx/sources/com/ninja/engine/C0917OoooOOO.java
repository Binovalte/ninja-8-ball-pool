package com.ninja.engine;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.OoooOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0917OoooOOO extends ClickableSpan {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static final String OooO0Oo = "ACCESSIBILITY_CLICKABLE_SPAN_ID";
    public final int OooO00o;
    public final C2247o0000OOO OooO0O0;
    public final int OooO0OO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public C0917OoooOOO(int i, @InterfaceC1485da C2247o0000OOO c2247o0000OOO, int i2) {
        this.OooO00o = i;
        this.OooO0O0 = c2247o0000OOO;
        this.OooO0OO = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@InterfaceC1485da View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(OooO0Oo, this.OooO00o);
        this.OooO0O0.o0000oO(this.OooO0OO, bundle);
    }
}
