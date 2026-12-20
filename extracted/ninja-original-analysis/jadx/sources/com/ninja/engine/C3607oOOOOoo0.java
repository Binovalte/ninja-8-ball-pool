package com.ninja.engine;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3607oOOOOoo0 implements InterfaceC2037lB<Drawable> {
    public final int OooO00o;
    public final boolean OooO0O0;
    public C3606oOOOOoo OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoo0$OooO00o */
    public static class OooO00o {
        public static final int OooO0OO = 300;
        public final int OooO00o;
        public boolean OooO0O0;

        public OooO00o() {
            this(300);
        }

        public C3607oOOOOoo0 OooO00o() {
            return new C3607oOOOOoo0(this.OooO00o, this.OooO0O0);
        }

        public OooO00o OooO0O0(boolean z) {
            this.OooO0O0 = z;
            return this;
        }

        public OooO00o(int i) {
            this.OooO00o = i;
        }
    }

    public C3607oOOOOoo0(int i, boolean z) {
        this.OooO00o = i;
        this.OooO0O0 = z;
    }

    @Override // com.ninja.engine.InterfaceC2037lB
    public InterfaceC1733hB<Drawable> OooO00o(EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        return enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE ? X9.OooO0O0() : OooO0O0();
    }

    public final InterfaceC1733hB<Drawable> OooO0O0() {
        if (this.OooO0OO == null) {
            this.OooO0OO = new C3606oOOOOoo(this.OooO00o, this.OooO0O0);
        }
        return this.OooO0OO;
    }
}
