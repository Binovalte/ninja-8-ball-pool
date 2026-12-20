package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: renamed from: com.ninja.engine.oOOooO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
public abstract class AbstractC3745oOOooO0O extends ReplacementSpan {

    @InterfaceC1485da
    public final DC OooO0O0;
    public final Paint.FontMetricsInt OooO00o = new Paint.FontMetricsInt();
    public short OooO0OO = -1;
    public short OooO0Oo = -1;
    public float OooO0o0 = 1.0f;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public AbstractC3745oOOooO0O(@InterfaceC1485da DC dc) {
        C1827ih.OooOOO0(dc, "rasterizer cannot be null");
        this.OooO0O0 = dc;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    public final int OooO00o() {
        return this.OooO0Oo;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    public final int OooO0O0() {
        return OooO0Oo().OooO0oO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public final float OooO0OO() {
        return this.OooO0o0;
    }

    @InterfaceC1485da
    public final DC OooO0Oo() {
        return this.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public final int OooO0o0() {
        return this.OooO0OO;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@InterfaceC1485da Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i, int i2, @InterfaceC0711Ka Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.OooO00o);
        Paint.FontMetricsInt fontMetricsInt2 = this.OooO00o;
        this.OooO0o0 = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.OooO0O0.OooO0o();
        this.OooO0Oo = (short) (this.OooO0O0.OooO0o() * this.OooO0o0);
        short sOooOO0O = (short) (this.OooO0O0.OooOO0O() * this.OooO0o0);
        this.OooO0OO = sOooOO0O;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.OooO00o;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sOooOO0O;
    }
}
