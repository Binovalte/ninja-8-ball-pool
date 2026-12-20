package com.ninja.engine;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.ninja.engine.gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(33)
public class C1712gr extends AbstractC1506dr {

    /* JADX INFO: renamed from: com.ninja.engine.gr$OooO00o */
    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (C1712gr.this.OooO0o0.isEmpty()) {
                return;
            }
            outline.setPath(C1712gr.this.OooO0o0);
        }
    }

    public C1712gr(@InterfaceC1485da View view) {
        OooOO0o(view);
    }

    @InterfaceC3578oOOO0o0
    private void OooOO0o(View view) {
        view.setOutlineProvider(new OooO00o());
    }

    @Override // com.ninja.engine.AbstractC1506dr
    public void OooO0O0(@InterfaceC1485da View view) {
        view.setClipToOutline(!OooOO0());
        if (OooOO0()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.ninja.engine.AbstractC1506dr
    public boolean OooOO0() {
        return this.OooO00o;
    }
}
