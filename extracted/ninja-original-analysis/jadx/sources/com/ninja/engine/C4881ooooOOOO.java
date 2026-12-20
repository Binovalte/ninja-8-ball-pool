package com.ninja.engine;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.ninja.engine.ooooOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4881ooooOOOO implements InterfaceC4882ooooOOOo {
    public static final InterfaceC4882ooooOOOo OooO00o = new C4881ooooOOOO();

    public static float OooO0o0(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float fOoooO = C1864jG.OoooO(childAt);
                if (fOoooO > f) {
                    f = fOoooO;
                }
            }
        }
        return f;
    }

    @Override // com.ninja.engine.InterfaceC4882ooooOOOo
    public void OooO00o(@InterfaceC1485da View view) {
        Object tag = view.getTag(C0596Gj.OooO0OO.OooO00o);
        if (tag instanceof Float) {
            C1864jG.o000o00O(view, ((Float) tag).floatValue());
        }
        view.setTag(C0596Gj.OooO0OO.OooO00o, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // com.ninja.engine.InterfaceC4882ooooOOOo
    public void OooO0Oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, float f, float f2, int i, boolean z) {
        if (z && view.getTag(C0596Gj.OooO0OO.OooO00o) == null) {
            Float fValueOf = Float.valueOf(C1864jG.OoooO(view));
            C1864jG.o000o00O(view, OooO0o0(recyclerView, view) + 1.0f);
            view.setTag(C0596Gj.OooO0OO.OooO00o, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // com.ninja.engine.InterfaceC4882ooooOOOo
    public void OooO0O0(@InterfaceC1485da View view) {
    }

    @Override // com.ninja.engine.InterfaceC4882ooooOOOo
    public void OooO0OO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, float f, float f2, int i, boolean z) {
    }
}
