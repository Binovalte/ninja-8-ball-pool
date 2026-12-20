package com.ninja.engine;

import android.graphics.Bitmap;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2733o0OOOo {
    public final T5 OooO00o;
    public final InterfaceC2734o0OOOo0 OooO0O0;
    public final EnumC3454oO0ooooo OooO0OO;
    public RunnableC2737o0OOOo0o OooO0Oo;

    public C2733o0OOOo(T5 t5, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, EnumC3454oO0ooooo enumC3454oO0ooooo) {
        this.OooO00o = t5;
        this.OooO0O0 = interfaceC2734o0OOOo0;
        this.OooO0OO = enumC3454oO0ooooo;
    }

    public static int OooO0O0(C0622Hg c0622Hg) {
        return C1465dF.OooO0oo(c0622Hg.OooO0Oo(), c0622Hg.OooO0O0(), c0622Hg.OooO00o());
    }

    @PH
    public C0593Gg OooO00o(C0622Hg... c0622HgArr) {
        long jOooO0o0 = (this.OooO00o.OooO0o0() - this.OooO00o.OooO0Oo()) + this.OooO0O0.OooO0o0();
        int iOooO0OO = 0;
        for (C0622Hg c0622Hg : c0622HgArr) {
            iOooO0OO += c0622Hg.OooO0OO();
        }
        float f = jOooO0o0 / iOooO0OO;
        HashMap map = new HashMap();
        for (C0622Hg c0622Hg2 : c0622HgArr) {
            map.put(c0622Hg2, Integer.valueOf(Math.round(c0622Hg2.OooO0OO() * f) / OooO0O0(c0622Hg2)));
        }
        return new C0593Gg(map);
    }

    public void OooO0OO(C0622Hg.OooO00o... oooO00oArr) {
        RunnableC2737o0OOOo0o runnableC2737o0OOOo0o = this.OooO0Oo;
        if (runnableC2737o0OOOo0o != null) {
            runnableC2737o0OOOo0o.OooO0O0();
        }
        C0622Hg[] c0622HgArr = new C0622Hg[oooO00oArr.length];
        for (int i = 0; i < oooO00oArr.length; i++) {
            C0622Hg.OooO00o oooO00o = oooO00oArr[i];
            if (oooO00o.OooO0O0() == null) {
                oooO00o.OooO0OO(this.OooO0OO == EnumC3454oO0ooooo.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            c0622HgArr[i] = oooO00o.OooO00o();
        }
        RunnableC2737o0OOOo0o runnableC2737o0OOOo0o2 = new RunnableC2737o0OOOo0o(this.OooO0O0, this.OooO00o, OooO00o(c0622HgArr));
        this.OooO0Oo = runnableC2737o0OOOo0o2;
        C1465dF.OooOoO0(runnableC2737o0OOOo0o2);
    }
}
