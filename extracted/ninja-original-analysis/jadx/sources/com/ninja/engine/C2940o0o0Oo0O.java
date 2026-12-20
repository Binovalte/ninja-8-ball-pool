package com.ninja.engine;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2940o0o0Oo0O extends VA {
    public static final String o0ooOO0 = "android:changeScroll:x";
    public static final String o0ooOOo = "android:changeScroll:y";
    public static final String[] o0ooOoO = {o0ooOO0, o0ooOOo};

    public C2940o0o0Oo0O() {
    }

    private void o0000O0(DB db) {
        db.OooO00o.put(o0ooOO0, Integer.valueOf(db.OooO0O0.getScrollX()));
        db.OooO00o.put(o0ooOOo, Integer.valueOf(db.OooO0O0.getScrollY()));
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (db == null || db2 == null) {
            return null;
        }
        View view = db2.OooO0O0;
        int iIntValue = ((Integer) db.OooO00o.get(o0ooOO0)).intValue();
        int iIntValue2 = ((Integer) db2.OooO00o.get(o0ooOO0)).intValue();
        int iIntValue3 = ((Integer) db.OooO00o.get(o0ooOOo)).intValue();
        int iIntValue4 = ((Integer) db2.OooO00o.get(o0ooOOo)).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return CB.OooO0OO(objectAnimatorOfInt, objectAnimatorOfInt2);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public String[] Oooooo() {
        return o0ooOoO;
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C2940o0o0Oo0O(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
