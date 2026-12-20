package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.ninja.engine.C2475o00Ooooo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.O00O00OO;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 extends C2475o00Ooooo {
    public boolean o0000o0;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class C0048OooO0O0 extends BottomSheetBehavior.AbstractC0371OooO0oO {
        public C0048OooO0O0() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0O0(@InterfaceC1485da View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0OO(@InterfaceC1485da View view, int i) {
            if (i == 5) {
                OooO0O0.this.o00O0o0();
            }
        }
    }

    public OooO0O0() {
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    public void o00O00o() {
        if (o00O0o0o(true)) {
            return;
        }
        super.o00O00o();
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    public void o00O00o0() {
        if (o00O0o0o(false)) {
            return;
        }
        super.o00O00o0();
    }

    @Override // com.ninja.engine.C2475o00Ooooo, com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1485da
    public Dialog o00O0O0o(@InterfaceC0711Ka Bundle bundle) {
        return new com.google.android.material.bottomsheet.OooO00o(OooOOoo(), o00O0O0());
    }

    public final void o00O0o0() {
        if (this.o0000o0) {
            super.o00O00o();
        } else {
            super.o00O00o0();
        }
    }

    public final void o00O0o0O(@InterfaceC1485da BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.o0000o0 = z;
        if (bottomSheetBehavior.getState() == 5) {
            o00O0o0();
            return;
        }
        if (o00O0() instanceof com.google.android.material.bottomsheet.OooO00o) {
            ((com.google.android.material.bottomsheet.OooO00o) o00O0()).OooOoO0();
        }
        bottomSheetBehavior.Oooooo(new C0048OooO0O0());
        bottomSheetBehavior.OooO00o(5);
    }

    public final boolean o00O0o0o(boolean z) {
        Dialog dialogO00O0 = o00O0();
        if (!(dialogO00O0 instanceof com.google.android.material.bottomsheet.OooO00o)) {
            return false;
        }
        com.google.android.material.bottomsheet.OooO00o oooO00o = (com.google.android.material.bottomsheet.OooO00o) dialogO00O0;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorOooOo0 = oooO00o.OooOo0();
        if (!bottomSheetBehaviorOooOo0.o0000O0() || !oooO00o.OooOo0O()) {
            return false;
        }
        o00O0o0O(bottomSheetBehaviorOooOo0, z);
        return true;
    }

    @SuppressLint({"ValidFragment"})
    public OooO0O0(@O00O00OO int i) {
        super(i);
    }
}
