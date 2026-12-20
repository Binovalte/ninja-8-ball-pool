package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "PoolingContainer")
public final class C5423wg {
    public static final int OooO00o = C1569ej.OooO00o.OooO0O0;
    public static final int OooO0O0 = C1569ej.OooO00o.OooO00o;

    @SuppressLint({"ExecutorRegistration"})
    public static final void OooO00o(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC5485xg interfaceC5485xg) {
        C4897ooooo0.OooOOOo(view, "<this>");
        C4897ooooo0.OooOOOo(interfaceC5485xg, "listener");
        OooO0Oo(view).OooO00o(interfaceC5485xg);
    }

    public static final void OooO0O0(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "<this>");
        Iterator<View> it = C5460xG.OooO(view).iterator();
        while (it.hasNext()) {
            OooO0Oo(it.next()).OooO0O0();
        }
    }

    public static final void OooO0OO(@InterfaceC1993ka ViewGroup viewGroup) {
        C4897ooooo0.OooOOOo(viewGroup, "<this>");
        Iterator<View> it = C5011qG.OooO0o0(viewGroup).iterator();
        while (it.hasNext()) {
            OooO0Oo(it.next()).OooO0O0();
        }
    }

    public static final C5551yg OooO0Oo(View view) {
        int i = OooO00o;
        C5551yg c5551yg = (C5551yg) view.getTag(i);
        if (c5551yg != null) {
            return c5551yg;
        }
        C5551yg c5551yg2 = new C5551yg();
        view.setTag(i, c5551yg2);
        return c5551yg2;
    }

    public static final boolean OooO0o(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "<this>");
        for (Object obj : C5460xG.OooOO0(view)) {
            if ((obj instanceof View) && OooO0o0((View) obj)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean OooO0o0(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "<this>");
        Object tag = view.getTag(OooO0O0);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static final void OooO0oO(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC5485xg interfaceC5485xg) {
        C4897ooooo0.OooOOOo(view, "<this>");
        C4897ooooo0.OooOOOo(interfaceC5485xg, "listener");
        OooO0Oo(view).OooO0OO(interfaceC5485xg);
    }

    public static final void OooO0oo(@InterfaceC1993ka View view, boolean z) {
        C4897ooooo0.OooOOOo(view, "<this>");
        view.setTag(OooO0O0, Boolean.valueOf(z));
    }
}
