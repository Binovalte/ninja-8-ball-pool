package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
@InterfaceC2410o00OO0OO
public class DC {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final int OooO0Oo = 0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final int OooO0o = 2;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final int OooO0o0 = 1;
    public static final ThreadLocal<C5208t6> OooO0oO = new ThreadLocal<>();
    public final int OooO00o;

    @InterfaceC1485da
    public final androidx.emoji2.text.OooO0o OooO0O0;
    public volatile int OooO0OO = 0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public DC(@InterfaceC1485da androidx.emoji2.text.OooO0o oooO0o, @InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooO0O0 = oooO0o;
        this.OooO00o = i;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public short OooO() {
        return OooO0oo().OoooOO0();
    }

    public void OooO00o(@InterfaceC1485da Canvas canvas, float f, float f2, @InterfaceC1485da Paint paint) {
        Typeface typefaceOooOO0 = this.OooO0O0.OooOO0();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceOooOO0);
        canvas.drawText(this.OooO0O0.OooO0o(), this.OooO00o * 2, 2, f, f2, paint);
        paint.setTypeface(typeface);
    }

    public int OooO0O0(int i) {
        return OooO0oo().Oooo000(i);
    }

    public int OooO0OO() {
        return OooO0oo().Oooo0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public short OooO0Oo() {
        return OooO0oo().Oooo0o0();
    }

    public int OooO0o() {
        return OooO0oo().OoooO0O();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @SuppressLint({"KotlinPropertyAccess"})
    public int OooO0o0() {
        return this.OooO0OO & 3;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooO0oO() {
        return OooO0oo().OoooO();
    }

    public final C5208t6 OooO0oo() {
        ThreadLocal<C5208t6> threadLocal = OooO0oO;
        C5208t6 c5208t6 = threadLocal.get();
        if (c5208t6 == null) {
            c5208t6 = new C5208t6();
            threadLocal.set(c5208t6);
        }
        this.OooO0O0.OooO0oO().Oooo0O0(c5208t6, this.OooO00o);
        return c5208t6;
    }

    @InterfaceC1485da
    public Typeface OooOO0() {
        return this.OooO0O0.OooOO0();
    }

    public int OooOO0O() {
        return OooO0oo().OoooOOo();
    }

    public boolean OooOO0o() {
        return OooO0oo().Oooo0oo();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    public void OooOOO() {
        this.OooO0OO = OooOOO0() ? 4 : 0;
    }

    public boolean OooOOO0() {
        return (this.OooO0OO & 4) > 0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOOOO(boolean z) {
        int iOooO0o0 = OooO0o0();
        if (z) {
            this.OooO0OO = iOooO0o0 | 4;
        } else {
            this.OooO0OO = iOooO0o0;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @SuppressLint({"KotlinPropertyAccess"})
    public void OooOOOo(boolean z) {
        int i = this.OooO0OO & 4;
        this.OooO0OO = z ? i | 2 : i | 1;
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(OooO0oO()));
        sb.append(", codepoints:");
        int iOooO0OO = OooO0OO();
        for (int i = 0; i < iOooO0OO; i++) {
            sb.append(Integer.toHexString(OooO0O0(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
