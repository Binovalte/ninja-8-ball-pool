package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.ninja.engine.C1659g5;
import com.ninja.engine.C2158n1;
import com.ninja.engine.C2421o00OOOOo;
import com.ninja.engine.C2431o00Oo000;
import com.ninja.engine.C2435o00Oo0Oo;
import com.ninja.engine.C2499o00o0OoO;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C2524o00oOOO0;
import com.ninja.engine.C5063r5;
import com.ninja.engine.E1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C2524o00oOOO0 {
    @Override // com.ninja.engine.C2524o00oOOO0
    @InterfaceC1485da
    public C2421o00OOOOo OooO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        return new C2158n1(context, attributeSet);
    }

    @Override // com.ninja.engine.C2524o00oOOO0
    @InterfaceC1485da
    public C2431o00Oo000 OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // com.ninja.engine.C2524o00oOOO0
    @InterfaceC1485da
    public C2435o00Oo0Oo OooO0o0(Context context, AttributeSet attributeSet) {
        return new E1(context, attributeSet);
    }

    @Override // com.ninja.engine.C2524o00oOOO0
    @InterfaceC1485da
    public C2499o00o0OoO OooOO0O(Context context, AttributeSet attributeSet) {
        return new C1659g5(context, attributeSet);
    }

    @Override // com.ninja.engine.C2524o00oOOO0
    @InterfaceC1485da
    public C2515o00oO000 OooOOOO(Context context, AttributeSet attributeSet) {
        return new C5063r5(context, attributeSet);
    }
}
