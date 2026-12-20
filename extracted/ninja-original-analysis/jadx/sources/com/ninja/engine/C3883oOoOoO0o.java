package com.ninja.engine;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3883oOoOoO0o extends KH {
    public static final String o000000O = "android:explode:screenBounds";
    public int[] o0O0O00;
    public static final TimeInterpolator o000OOo = new DecelerateInterpolator();
    public static final TimeInterpolator o000000 = new AccelerateInterpolator();

    public C3883oOoOoO0o() {
        this.o0O0O00 = new int[2];
        o0000(new C3049o0oo0Oo());
    }

    private void o0000O0(DB db) {
        View view = db.OooO0O0;
        view.getLocationOnScreen(this.o0O0O00);
        int[] iArr = this.o0O0O00;
        int i = iArr[0];
        int i2 = iArr[1];
        db.OooO00o.put(o000000O, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    public static float o0000Oo(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static float o0000OoO(View view, int i, int i2) {
        return o0000Oo(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    @Override // com.ninja.engine.KH, com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        super.OooOo00(db);
        o0000O0(db);
    }

    @Override // com.ninja.engine.KH, com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        super.OooOo0o(db);
        o0000O0(db);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OO0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db2 == null) {
            return null;
        }
        Rect rect = (Rect) db2.OooO00o.get(o000000O);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        o0000o0(viewGroup, rect, this.o0O0O00);
        int[] iArr = this.o0O0O00;
        return FB.OooO00o(view, db2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, o000OOo, this);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        float f;
        float f2;
        if (db == null) {
            return null;
        }
        Rect rect = (Rect) db.OooO00o.get(o000000O);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) db.OooO0O0.getTag(C0749Lj.OooO00o.OooOO0O);
        if (iArr != null) {
            int i3 = iArr[0];
            f = (i3 - rect.left) + translationX;
            int i4 = iArr[1];
            f2 = (i4 - rect.top) + translationY;
            rect.offsetTo(i3, i4);
        } else {
            f = translationX;
            f2 = translationY;
        }
        o0000o0(viewGroup, rect, this.o0O0O00);
        int[] iArr2 = this.o0O0O00;
        return FB.OooO00o(view, db, i, i2, translationX, translationY, f + iArr2[0], f2 + iArr2[1], o000000, this);
    }

    public final void o0000o0(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.o0O0O00);
        int[] iArr2 = this.o0O0O00;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect rectOoooO0O = OoooO0O();
        if (rectOoooO0O == null) {
            width = (view.getWidth() / 2) + i + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i2 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = rectOoooO0O.centerX();
            iCenterY = rectOoooO0O.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fO0000Oo = o0000Oo(fCenterX, fCenterY);
        float fO0000OoO = o0000OoO(view, width - i, iCenterY - i2);
        iArr[0] = Math.round((fCenterX / fO0000Oo) * fO0000OoO);
        iArr[1] = Math.round(fO0000OoO * (fCenterY / fO0000Oo));
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C3883oOoOoO0o(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0O0O00 = new int[2];
        o0000(new C3049o0oo0Oo());
    }
}
