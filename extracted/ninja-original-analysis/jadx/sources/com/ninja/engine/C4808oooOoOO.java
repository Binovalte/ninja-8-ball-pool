package com.ninja.engine;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4808oooOoOO {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("x", "y");

    /* JADX INFO: renamed from: com.ninja.engine.oooOoOO$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[AbstractC4798oooOOoo0.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[AbstractC4798oooOOoo0.OooO0O0.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        float fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
        float fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
        while (abstractC4798oooOOoo0.OooOoOO() != AbstractC4798oooOOoo0.OooO0O0.END_ARRAY) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        abstractC4798oooOOoo0.OooO0Oo();
        return new PointF(fOooOO0o * f, fOooOO0o2 * f);
    }

    public static PointF OooO0O0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        float fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
        float fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        return new PointF(fOooOO0o * f, fOooOO0o2 * f);
    }

    public static PointF OooO0OO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        float fOooO0oO = 0.0f;
        float fOooO0oO2 = 0.0f;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                fOooO0oO = OooO0oO(abstractC4798oooOOoo0);
            } else if (iOooo0O0 != 1) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                fOooO0oO2 = OooO0oO(abstractC4798oooOOoo0);
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        return new PointF(fOooO0oO * f, fOooO0oO2 * f);
    }

    @InterfaceC3158oO0000O
    public static int OooO0Oo(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        int iOooOO0o = (int) (abstractC4798oooOOoo0.OooOO0o() * 255.0d);
        int iOooOO0o2 = (int) (abstractC4798oooOOoo0.OooOO0o() * 255.0d);
        int iOooOO0o3 = (int) (abstractC4798oooOOoo0.OooOO0o() * 255.0d);
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        abstractC4798oooOOoo0.OooO0Oo();
        return Color.argb(255, iOooOO0o, iOooOO0o2, iOooOO0o3);
    }

    public static List<PointF> OooO0o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC4798oooOOoo0.OooO0O0();
        while (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY) {
            abstractC4798oooOOoo0.OooO0O0();
            arrayList.add(OooO0o0(abstractC4798oooOOoo0, f));
            abstractC4798oooOOoo0.OooO0Oo();
        }
        abstractC4798oooOOoo0.OooO0Oo();
        return arrayList;
    }

    public static PointF OooO0o0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        int i = OooO00o.OooO00o[abstractC4798oooOOoo0.OooOoOO().ordinal()];
        if (i == 1) {
            return OooO0O0(abstractC4798oooOOoo0, f);
        }
        if (i == 2) {
            return OooO00o(abstractC4798oooOOoo0, f);
        }
        if (i == 3) {
            return OooO0OO(abstractC4798oooOOoo0, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + abstractC4798oooOOoo0.OooOoOO());
    }

    public static float OooO0oO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) throws IOException {
        AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO = abstractC4798oooOOoo0.OooOoOO();
        int i = OooO00o.OooO00o[oooO0O0OooOoOO.ordinal()];
        if (i == 1) {
            return (float) abstractC4798oooOOoo0.OooOO0o();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + oooO0O0OooOoOO);
        }
        abstractC4798oooOOoo0.OooO0O0();
        float fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        abstractC4798oooOOoo0.OooO0Oo();
        return fOooOO0o;
    }
}
