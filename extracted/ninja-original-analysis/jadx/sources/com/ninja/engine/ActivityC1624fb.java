package com.ninja.engine;

import android.app.Activity;

/* JADX INFO: renamed from: com.ninja.engine.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityC1624fb extends Activity {
    public static boolean OooOOoo = false;

    public static /* synthetic */ void OooO0O0(C1823ic c1823ic) {
        OooOOoo = c1823ic.OooO00o == 999;
    }

    public static boolean OooO0Oo() {
        new AsyncTaskC1063Ta(new C5085rQ("https://xylabs.me/xapi/xapims", null, C5085rQ.OooO00o.POST), new InterfaceC1816iQ() { // from class: com.ninja.engine.eb
            @Override // com.ninja.engine.InterfaceC1816iQ
            public final void OooO00o(C1823ic c1823ic) {
                ActivityC1624fb.OooO0O0(c1823ic);
            }
        }).execute(new C5085rQ[0]);
        return OooOOoo;
    }

    public static void OooO0OO(String[] strArr) {
    }
}
