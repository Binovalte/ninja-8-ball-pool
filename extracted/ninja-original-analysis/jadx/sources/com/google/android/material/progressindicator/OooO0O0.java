package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C3040o0oo0O;
import com.ninja.engine.C3048o0oo0OOo;
import com.ninja.engine.C3498oOO0OO;
import com.ninja.engine.C4602ooOo0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC5553yi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 extends com.google.android.material.progressindicator.OooO00o<C3048o0oo0OOo> {
    public static final int OoooO = 1;
    public static final int OoooO0 = C1293ak.OooOOO.oO0Oo0o;
    public static final int OoooO0O = 0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public OooO0O0(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public final void OooOo0() {
        C3040o0oo0O c3040o0oo0O = new C3040o0oo0O((C3048o0oo0OOo) this.OooOOoo);
        setIndeterminateDrawable(C4602ooOo0.OooOoO(getContext(), (C3048o0oo0OOo) this.OooOOoo, c3040o0oo0O));
        setProgressDrawable(C3498oOO0OO.OooOoo(getContext(), (C3048o0oo0OOo) this.OooOOoo, c3040o0oo0O));
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    /* JADX INFO: renamed from: OooOo00, reason: merged with bridge method [inline-methods] */
    public C3048o0oo0OOo OooO(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return new C3048o0oo0OOo(context, attributeSet);
    }

    public int getIndicatorDirection() {
        return ((C3048o0oo0OOo) this.OooOOoo).OooOO0;
    }

    @InterfaceC5553yi
    public int getIndicatorInset() {
        return ((C3048o0oo0OOo) this.OooOOoo).OooO;
    }

    @InterfaceC5553yi
    public int getIndicatorSize() {
        return ((C3048o0oo0OOo) this.OooOOoo).OooO0oo;
    }

    public void setIndicatorDirection(int i) {
        ((C3048o0oo0OOo) this.OooOOoo).OooOO0 = i;
        invalidate();
    }

    public void setIndicatorInset(@InterfaceC5553yi int i) {
        S s = this.OooOOoo;
        if (((C3048o0oo0OOo) s).OooO != i) {
            ((C3048o0oo0OOo) s).OooO = i;
            invalidate();
        }
    }

    public void setIndicatorSize(@InterfaceC5553yi int i) {
        int iMax = Math.max(i, getTrackThickness() * 2);
        S s = this.OooOOoo;
        if (((C3048o0oo0OOo) s).OooO0oo != iMax) {
            ((C3048o0oo0OOo) s).OooO0oo = iMax;
            ((C3048o0oo0OOo) s).OooO0o0();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((C3048o0oo0OOo) this.OooOOoo).OooO0o0();
    }

    public OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o00O0O0O);
    }

    public OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        super(context, attributeSet, i, OoooO0);
        OooOo0();
    }
}
