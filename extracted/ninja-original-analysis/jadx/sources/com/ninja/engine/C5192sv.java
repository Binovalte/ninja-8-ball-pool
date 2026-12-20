package com.ninja.engine;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.ninja.engine.sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C5192sv {
    public static final int OooOOOO;
    public static final float OooOOOo = 0.0f;
    public static final String OooOOo = "android.text.TextDirectionHeuristic";
    public static final float OooOOo0 = 1.0f;
    public static final String OooOOoo = "android.text.TextDirectionHeuristics";

    @InterfaceC0711Ka
    public static Object OooOo = null;
    public static final String OooOo0 = "RTL";
    public static final String OooOo00 = "LTR";
    public static boolean OooOo0O;

    @InterfaceC0711Ka
    public static Constructor<StaticLayout> OooOo0o;
    public CharSequence OooO00o;
    public final TextPaint OooO0O0;
    public final int OooO0OO;
    public int OooO0o0;
    public boolean OooOO0o;

    @InterfaceC0711Ka
    public InterfaceC5254tv OooOOO;
    public int OooO0Oo = 0;
    public Layout.Alignment OooO0o = Layout.Alignment.ALIGN_NORMAL;
    public int OooO0oO = Integer.MAX_VALUE;
    public float OooO0oo = 0.0f;
    public float OooO = 1.0f;
    public int OooOO0 = OooOOOO;
    public boolean OooOO0O = true;

    @InterfaceC0711Ka
    public TextUtils.TruncateAt OooOOO0 = null;

    /* JADX INFO: renamed from: com.ninja.engine.sv$OooO00o */
    public static class OooO00o extends Exception {
        public OooO00o(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        OooOOOO = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public C5192sv(CharSequence charSequence, TextPaint textPaint, int i) {
        this.OooO00o = charSequence;
        this.OooO0O0 = textPaint;
        this.OooO0OO = i;
        this.OooO0o0 = charSequence.length();
    }

    @InterfaceC1485da
    public static C5192sv OooO0OO(@InterfaceC1485da CharSequence charSequence, @InterfaceC1485da TextPaint textPaint, @InterfaceC4663ooOoOooO(from = 0) int i) {
        return new C5192sv(charSequence, textPaint, i);
    }

    public C5192sv OooO(boolean z) {
        this.OooOO0o = z;
        return this;
    }

    public StaticLayout OooO00o() throws OooO00o {
        if (this.OooO00o == null) {
            this.OooO00o = "";
        }
        int iMax = Math.max(0, this.OooO0OO);
        CharSequence charSequenceEllipsize = this.OooO00o;
        if (this.OooO0oO == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.OooO0O0, iMax, this.OooOOO0);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.OooO0o0);
        this.OooO0o0 = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            OooO0O0();
            try {
                return (StaticLayout) ((Constructor) C1827ih.OooOO0o(OooOo0o)).newInstance(charSequenceEllipsize, Integer.valueOf(this.OooO0Oo), Integer.valueOf(this.OooO0o0), this.OooO0O0, Integer.valueOf(iMax), this.OooO0o, C1827ih.OooOO0o(OooOo), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.OooOO0O), null, Integer.valueOf(iMax), Integer.valueOf(this.OooO0oO));
            } catch (Exception e) {
                throw new OooO00o(e);
            }
        }
        if (this.OooOO0o && this.OooO0oO == 1) {
            this.OooO0o = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.OooO0Oo, iMin, this.OooO0O0, iMax);
        builderObtain.setAlignment(this.OooO0o);
        builderObtain.setIncludePad(this.OooOO0O);
        builderObtain.setTextDirection(this.OooOO0o ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.OooOOO0;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.OooO0oO);
        float f = this.OooO0oo;
        if (f != 0.0f || this.OooO != 1.0f) {
            builderObtain.setLineSpacing(f, this.OooO);
        }
        if (this.OooO0oO > 1) {
            builderObtain.setHyphenationFrequency(this.OooOO0);
        }
        InterfaceC5254tv interfaceC5254tv = this.OooOOO;
        if (interfaceC5254tv != null) {
            interfaceC5254tv.OooO00o(builderObtain);
        }
        return builderObtain.build();
    }

    public final void OooO0O0() throws OooO00o {
        if (OooOo0O) {
            return;
        }
        try {
            OooOo = this.OooOO0o && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            OooOo0o = declaredConstructor;
            declaredConstructor.setAccessible(true);
            OooOo0O = true;
        } catch (Exception e) {
            throw new OooO00o(e);
        }
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooO0Oo(@InterfaceC1485da Layout.Alignment alignment) {
        this.OooO0o = alignment;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooO0o(@InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooO0o0 = i;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooO0o0(@InterfaceC0711Ka TextUtils.TruncateAt truncateAt) {
        this.OooOOO0 = truncateAt;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooO0oO(int i) {
        this.OooOO0 = i;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooO0oo(boolean z) {
        this.OooOO0O = z;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooOO0(float f, float f2) {
        this.OooO0oo = f;
        this.OooO = f2;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooOO0O(@InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooO0oO = i;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooOO0o(@InterfaceC4663ooOoOooO(from = 0) int i) {
        this.OooO0Oo = i;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C5192sv OooOOO0(@InterfaceC0711Ka InterfaceC5254tv interfaceC5254tv) {
        this.OooOOO = interfaceC5254tv;
        return this;
    }
}
