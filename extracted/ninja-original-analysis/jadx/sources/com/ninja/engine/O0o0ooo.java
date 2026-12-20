package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class O0o0ooo extends o0OO0OoO {
    public int OooO;
    public int OooO0oo;
    public boolean OooOO0;

    @InterfaceC5553yi
    public int OooOO0O;

    public O0o0ooo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0000);
    }

    @Override // com.ninja.engine.o0OO0OoO
    public void OooO0o0() {
        super.OooO0o0();
        if (this.OooOO0O < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.OooO0oo == 0) {
            if (this.OooO0O0 > 0 && this.OooO0oO == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.OooO0OO.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public O0o0ooo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        this(context, attributeSet, i, LinearProgressIndicator.OoooO0);
    }

    public O0o0ooo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oOO00o0, C1293ak.OooO0OO.o0o0000, LinearProgressIndicator.OoooO0, new int[0]);
        this.OooO0oo = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOO00ooo, 1);
        this.OooO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOO00o0O, 0);
        this.OooOO0O = Math.min(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO00o0o, 0), this.OooO00o);
        typedArrayOooOO0O.recycle();
        OooO0o0();
        this.OooOO0 = this.OooO == 1;
    }
}
