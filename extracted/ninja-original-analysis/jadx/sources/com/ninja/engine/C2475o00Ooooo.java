package com.ninja.engine;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ninja.engine.o00Ooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2475o00Ooooo extends DialogInterfaceOnCancelListenerC3515oOO0o0OO {
    public C2475o00Ooooo() {
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1485da
    public Dialog o00O0O0o(@InterfaceC0711Ka Bundle bundle) {
        return new DialogC2474o00OoooO(OooOOoo(), o00O0O0());
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o00O0Oo(@InterfaceC1485da Dialog dialog, int i) {
        if (!(dialog instanceof DialogC2474o00OoooO)) {
            super.o00O0Oo(dialog, i);
            return;
        }
        DialogC2474o00OoooO dialogC2474o00OoooO = (DialogC2474o00OoooO) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC2474o00OoooO.OooOOO(1);
    }

    public C2475o00Ooooo(@O00O00OO int i) {
        super(i);
    }
}
