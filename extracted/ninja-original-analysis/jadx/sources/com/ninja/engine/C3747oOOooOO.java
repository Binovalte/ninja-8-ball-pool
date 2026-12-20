package com.ninja.engine;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
public class C3747oOOooOO implements TransformationMethod {

    @InterfaceC0711Ka
    public final TransformationMethod OooO00o;

    public C3747oOOooOO(@InterfaceC0711Ka TransformationMethod transformationMethod) {
        this.OooO00o = transformationMethod;
    }

    public TransformationMethod OooO00o() {
        return this.OooO00o;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC1485da View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.OooO00o;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || androidx.emoji2.text.OooO0OO.OooO0OO().OooO() != 1) ? charSequence : androidx.emoji2.text.OooO0OO.OooO0OO().OooOo(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
        TransformationMethod transformationMethod = this.OooO00o;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z, i, rect);
        }
    }
}
