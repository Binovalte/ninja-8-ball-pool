package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C3599oOOOOO {

    @InterfaceC3158oO0000O
    public final int OooO;
    public final String OooO00o;
    public final String OooO0O0;
    public final float OooO0OO;
    public final OooO00o OooO0Oo;
    public final float OooO0o;
    public final int OooO0o0;
    public final float OooO0oO;

    @InterfaceC3158oO0000O
    public final int OooO0oo;
    public final float OooOO0;
    public final boolean OooOO0O;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOO$OooO00o */
    public enum OooO00o {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C3599oOOOOO(String str, String str2, float f, OooO00o oooO00o, int i, float f2, float f3, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3, float f4, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0OO = f;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = i;
        this.OooO0o = f2;
        this.OooO0oO = f3;
        this.OooO0oo = i2;
        this.OooO = i3;
        this.OooOO0 = f4;
        this.OooOO0O = z;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.OooO00o.hashCode() * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0OO)) * 31) + this.OooO0Oo.ordinal()) * 31) + this.OooO0o0;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.OooO0o);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.OooO0oo;
    }
}
