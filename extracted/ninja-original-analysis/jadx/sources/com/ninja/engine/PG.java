package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PG<T> implements C2955o0oO0oOo.OooO0O0<T>, InterfaceC0531Dt {
    public int[] OooO00o;
    public OooO00o OooO0O0;

    public PG() {
    }

    @Override // com.ninja.engine.C2955o0oO0oOo.OooO0O0
    @InterfaceC0711Ka
    public int[] OooO00o(@InterfaceC1485da T t, int i, int i2) {
        int[] iArr = this.OooO00o;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public void OooO0O0(@InterfaceC1485da View view) {
        if (this.OooO00o == null && this.OooO0O0 == null) {
            OooO00o oooO00o = new OooO00o(view);
            this.OooO0O0 = oooO00o;
            oooO00o.OooOOo(this);
        }
    }

    @Override // com.ninja.engine.InterfaceC0531Dt
    public void OooO0o0(int i, int i2) {
        this.OooO00o = new int[]{i, i2};
        this.OooO0O0 = null;
    }

    public PG(@InterfaceC1485da View view) {
        OooO00o oooO00o = new OooO00o(view);
        this.OooO0O0 = oooO00o;
        oooO00o.OooOOo(this);
    }

    public static final class OooO00o extends AbstractC3389oO0oO0<View, Object> {
        public OooO00o(@InterfaceC1485da View view) {
            super(view);
        }

        @Override // com.ninja.engine.AbstractC3389oO0oO0
        public void OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0O(@InterfaceC1485da Object obj, @InterfaceC0711Ka InterfaceC1733hB<? super Object> interfaceC1733hB) {
        }
    }
}
