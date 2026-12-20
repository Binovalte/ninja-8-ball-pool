package com.ninja.engine;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.Ot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0938Ot extends LinearLayoutManager {
    public static final float Oooo0oo = 100.0f;

    /* JADX INFO: renamed from: com.ninja.engine.Ot$OooO00o */
    public class OooO00o extends androidx.recyclerview.widget.OooOOOO {
        public OooO00o(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public float OooOo0o(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public C0938Ot(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000oo0O(RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        OooO00o oooO00o = new OooO00o(recyclerView.getContext());
        oooO00o.OooOOo0(i);
        o000oo0o(oooO00o);
    }
}
