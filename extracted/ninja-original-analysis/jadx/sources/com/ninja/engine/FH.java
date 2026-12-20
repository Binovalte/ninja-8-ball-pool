package com.ninja.engine;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class FH {
    public static final int[] OooO00o = {android.R.attr.stateListAnimator};

    public static void OooO00o(@InterfaceC1485da View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    public static void OooO0O0(@InterfaceC1485da View view, float f) {
        int integer = view.getResources().getInteger(C1293ak.OooO.OooO0OO);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{android.R.attr.state_enabled, C1293ak.OooO0OO.oO0OOOOo, -C1293ak.OooO0OO.oO00o0OO}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j));
        stateListAnimator.addState(new int[]{android.R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    public static void OooO0OO(@InterfaceC1485da View view, AttributeSet attributeSet, int i, int i2) {
        Context context = view.getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, OooO00o, i, i2, new int[0]);
        try {
            if (typedArrayOooOO0O.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayOooOO0O.getResourceId(0, 0)));
            }
        } finally {
            typedArrayOooOO0O.recycle();
        }
    }
}
