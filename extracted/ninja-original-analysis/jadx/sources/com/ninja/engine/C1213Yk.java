package com.ninja.engine;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: com.ninja.engine.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1213Yk implements TypeEvaluator<Rect> {
    public final Rect OooO00o;

    public C1213Yk(@InterfaceC1485da Rect rect) {
        this.OooO00o = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        int i = rect.left;
        int i2 = i + ((int) ((rect2.left - i) * f));
        int i3 = rect.top;
        int i4 = i3 + ((int) ((rect2.top - i3) * f));
        int i5 = rect.right;
        int i6 = i5 + ((int) ((rect2.right - i5) * f));
        int i7 = rect.bottom;
        this.OooO00o.set(i2, i4, i6, i7 + ((int) ((rect2.bottom - i7) * f)));
        return this.OooO00o;
    }
}
