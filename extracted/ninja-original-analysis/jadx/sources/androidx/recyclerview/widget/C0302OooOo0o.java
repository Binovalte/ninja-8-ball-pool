package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0302OooOo0o {
    public static int OooO00o(RecyclerView.C0330OooOooO c0330OooOooO, OooOo00 oooOo00, View view, View view2, RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, boolean z) {
        if (abstractC0317OooOOOo.o000oOoO() == 0 || c0330OooOooO.OooO0Oo() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(abstractC0317OooOOOo.o0ooOoO(view) - abstractC0317OooOOOo.o0ooOoO(view2)) + 1;
        }
        return Math.min(oooOo00.OooOOOO(), oooOo00.OooO0Oo(view2) - oooOo00.OooO0oO(view));
    }

    public static int OooO0O0(RecyclerView.C0330OooOooO c0330OooOooO, OooOo00 oooOo00, View view, View view2, RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, boolean z, boolean z2) {
        if (abstractC0317OooOOOo.o000oOoO() == 0 || c0330OooOooO.OooO0Oo() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (c0330OooOooO.OooO0Oo() - Math.max(abstractC0317OooOOOo.o0ooOoO(view), abstractC0317OooOOOo.o0ooOoO(view2))) - 1) : Math.max(0, Math.min(abstractC0317OooOOOo.o0ooOoO(view), abstractC0317OooOOOo.o0ooOoO(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(oooOo00.OooO0Oo(view2) - oooOo00.OooO0oO(view)) / (Math.abs(abstractC0317OooOOOo.o0ooOoO(view) - abstractC0317OooOOOo.o0ooOoO(view2)) + 1))) + (oooOo00.OooOOO() - oooOo00.OooO0oO(view)));
        }
        return iMax;
    }

    public static int OooO0OO(RecyclerView.C0330OooOooO c0330OooOooO, OooOo00 oooOo00, View view, View view2, RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, boolean z) {
        if (abstractC0317OooOOOo.o000oOoO() == 0 || c0330OooOooO.OooO0Oo() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0330OooOooO.OooO0Oo();
        }
        return (int) (((oooOo00.OooO0Oo(view2) - oooOo00.OooO0oO(view)) / (Math.abs(abstractC0317OooOOOo.o0ooOoO(view) - abstractC0317OooOOOo.o0ooOoO(view2)) + 1)) * c0330OooOooO.OooO0Oo());
    }
}
