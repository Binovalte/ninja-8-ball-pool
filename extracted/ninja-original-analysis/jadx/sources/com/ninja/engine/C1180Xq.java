package com.ninja.engine;

import android.graphics.Paint;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Xq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1180Xq implements InterfaceC4563ooOOOoo0 {
    public final float OooO;
    public final String OooO00o;

    @InterfaceC0711Ka
    public final C2366o00O000o OooO0O0;
    public final List<C2366o00O000o> OooO0OO;
    public final C2364o00O000 OooO0Oo;
    public final C2366o00O000o OooO0o;
    public final C2367o00O00O OooO0o0;
    public final OooO0O0 OooO0oO;
    public final OooO0OO OooO0oo;
    public final boolean OooOO0;

    /* JADX INFO: renamed from: com.ninja.engine.Xq$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[OooO0OO.values().length];
            OooO0O0 = iArr;
            try {
                iArr[OooO0OO.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[OooO0OO.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[OooO0OO.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[OooO0O0.values().length];
            OooO00o = iArr2;
            try {
                iArr2[OooO0O0.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0O0.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[OooO0O0.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xq$OooO0O0 */
    public enum OooO0O0 {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap OooO0OO() {
            int i = OooO00o.OooO00o[ordinal()];
            if (i != 1) {
                return i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xq$OooO0OO */
    public enum OooO0OO {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join OooO0OO() {
            int i = OooO00o.OooO0O0[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public C1180Xq(String str, @InterfaceC0711Ka C2366o00O000o c2366o00O000o, List<C2366o00O000o> list, C2364o00O000 c2364o00O000, C2367o00O00O c2367o00O00O, C2366o00O000o c2366o00O000o2, OooO0O0 oooO0O0, OooO0OO oooO0OO, float f, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = c2366o00O000o;
        this.OooO0OO = list;
        this.OooO0Oo = c2364o00O000;
        this.OooO0o0 = c2367o00O00O;
        this.OooO0o = c2366o00O000o2;
        this.OooO0oO = oooO0O0;
        this.OooO0oo = oooO0OO;
        this.OooO = f;
        this.OooOO0 = z;
    }

    public C2367o00O00O OooO() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C5255tw(c1937k, abstractC2699o0OO00oo, this);
    }

    public OooO0O0 OooO0O0() {
        return this.OooO0oO;
    }

    public C2364o00O000 OooO0OO() {
        return this.OooO0Oo;
    }

    public C2366o00O000o OooO0Oo() {
        return this.OooO0O0;
    }

    public List<C2366o00O000o> OooO0o() {
        return this.OooO0OO;
    }

    public OooO0OO OooO0o0() {
        return this.OooO0oo;
    }

    public float OooO0oO() {
        return this.OooO;
    }

    public String OooO0oo() {
        return this.OooO00o;
    }

    public C2366o00O000o OooOO0() {
        return this.OooO0o;
    }

    public boolean OooOO0O() {
        return this.OooOO0;
    }
}
