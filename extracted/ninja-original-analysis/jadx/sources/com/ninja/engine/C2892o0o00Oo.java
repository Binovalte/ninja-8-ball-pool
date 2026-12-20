package com.ninja.engine;

import android.graphics.Typeface;

/* JADX INFO: renamed from: com.ninja.engine.o0o00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C2892o0o00Oo extends AbstractC5136ry {
    public final Typeface OooO00o;
    public final OooO00o OooO0O0;
    public boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.o0o00Oo$OooO00o */
    public interface OooO00o {
        void OooO00o(Typeface typeface);
    }

    public C2892o0o00Oo(OooO00o oooO00o, Typeface typeface) {
        this.OooO00o = typeface;
        this.OooO0O0 = oooO00o;
    }

    @Override // com.ninja.engine.AbstractC5136ry
    public void OooO00o(int i) {
        OooO0Oo(this.OooO00o);
    }

    @Override // com.ninja.engine.AbstractC5136ry
    public void OooO0O0(Typeface typeface, boolean z) {
        OooO0Oo(typeface);
    }

    public void OooO0OO() {
        this.OooO0OO = true;
    }

    public final void OooO0Oo(Typeface typeface) {
        if (this.OooO0OO) {
            return;
        }
        this.OooO0O0.OooO00o(typeface);
    }
}
