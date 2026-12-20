package com.ninja.engine;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* JADX INFO: renamed from: com.ninja.engine.gG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1670gG<R> implements InterfaceC2037lB<R> {
    public final C1739hH.OooO00o OooO00o;
    public InterfaceC1733hB<R> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.gG$OooO00o */
    public static class OooO00o implements C1739hH.OooO00o {
        public final Animation OooO00o;

        public OooO00o(Animation animation) {
            this.OooO00o = animation;
        }

        @Override // com.ninja.engine.C1739hH.OooO00o
        public Animation OooO00o(Context context) {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.gG$OooO0O0 */
    public static class OooO0O0 implements C1739hH.OooO00o {
        public final int OooO00o;

        public OooO0O0(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C1739hH.OooO00o
        public Animation OooO00o(Context context) {
            return AnimationUtils.loadAnimation(context, this.OooO00o);
        }
    }

    public C1670gG(int i) {
        this(new OooO0O0(i));
    }

    @Override // com.ninja.engine.InterfaceC2037lB
    public InterfaceC1733hB<R> OooO00o(EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        if (enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE || !z) {
            return X9.OooO0O0();
        }
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new C1739hH(this.OooO00o);
        }
        return this.OooO0O0;
    }

    public C1670gG(Animation animation) {
        this(new OooO00o(animation));
    }

    public C1670gG(C1739hH.OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }
}
