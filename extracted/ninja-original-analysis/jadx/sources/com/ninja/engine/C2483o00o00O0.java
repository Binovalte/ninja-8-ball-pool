package com.ninja.engine;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.o00o00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2483o00o00O0 {

    @InterfaceC1485da
    public final TextView OooO00o;

    @InterfaceC1485da
    public final C3746oOOooO0o OooO0O0;

    public C2483o00o00O0(@InterfaceC1485da TextView textView) {
        this.OooO00o = textView;
        this.OooO0O0 = new C3746oOOooO0o(textView, false);
    }

    @InterfaceC1485da
    public InputFilter[] OooO00o(@InterfaceC1485da InputFilter[] inputFilterArr) {
        return this.OooO0O0.OooO00o(inputFilterArr);
    }

    public boolean OooO0O0() {
        return this.OooO0O0.OooO0O0();
    }

    public void OooO0OO(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.OooO00o.getContext().obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o0ooOOo, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00000Oo) ? typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00000Oo, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            OooO0o0(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void OooO0Oo(boolean z) {
        this.OooO0O0.OooO0OO(z);
    }

    @InterfaceC0711Ka
    public TransformationMethod OooO0o(@InterfaceC0711Ka TransformationMethod transformationMethod) {
        return this.OooO0O0.OooO0o(transformationMethod);
    }

    public void OooO0o0(boolean z) {
        this.OooO0O0.OooO0Oo(z);
    }
}
