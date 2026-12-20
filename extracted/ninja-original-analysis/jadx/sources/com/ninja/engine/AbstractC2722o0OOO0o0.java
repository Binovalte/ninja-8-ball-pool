package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.o0OOO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2722o0OOO0o0<R> implements InterfaceC2037lB<R> {
    public final InterfaceC2037lB<Drawable> OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0OOO0o0$OooO00o */
    public final class OooO00o implements InterfaceC1733hB<R> {
        public final InterfaceC1733hB<Drawable> OooO00o;

        public OooO00o(InterfaceC1733hB<Drawable> interfaceC1733hB) {
            this.OooO00o = interfaceC1733hB;
        }

        @Override // com.ninja.engine.InterfaceC1733hB
        public boolean OooO00o(R r, InterfaceC1733hB.OooO00o oooO00o) {
            return this.OooO00o.OooO00o(new BitmapDrawable(oooO00o.OooO00o().getResources(), AbstractC2722o0OOO0o0.this.OooO0O0(r)), oooO00o);
        }
    }

    public AbstractC2722o0OOO0o0(InterfaceC2037lB<Drawable> interfaceC2037lB) {
        this.OooO00o = interfaceC2037lB;
    }

    @Override // com.ninja.engine.InterfaceC2037lB
    public InterfaceC1733hB<R> OooO00o(EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        return new OooO00o(this.OooO00o.OooO00o(enumC3413oO0oOo, z));
    }

    public abstract Bitmap OooO0O0(R r);
}
