package com.google.android.material.carousel;

import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C3348oO0OooO0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.InterfaceC4054oo000OO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 {
    public final float OooO00o;
    public final List<OooO0OO> OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;

    /* JADX INFO: renamed from: com.google.android.material.carousel.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public static final class C0049OooO0O0 {
        public static final int OooOO0 = -1;
        public static final float OooOO0O = Float.MIN_VALUE;
        public final float OooO00o;
        public final float OooO0O0;
        public OooO0OO OooO0Oo;
        public OooO0OO OooO0o0;
        public final List<OooO0OO> OooO0OO = new ArrayList();
        public int OooO0o = -1;
        public int OooO0oO = -1;
        public float OooO0oo = 0.0f;
        public int OooO = -1;

        public C0049OooO0O0(float f, float f2) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
        }

        public static float OooOO0(float f, float f2, int i, int i2) {
            return (f - (i * f2)) + (i2 * f2);
        }

        @InterfaceC1485da
        public OooO0O0 OooO() {
            if (this.OooO0Oo == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.OooO0OO.size(); i++) {
                OooO0OO oooO0OO = this.OooO0OO.get(i);
                arrayList.add(new OooO0OO(OooOO0(this.OooO0Oo.OooO0O0, this.OooO00o, this.OooO0o, i), oooO0OO.OooO0O0, oooO0OO.OooO0OO, oooO0OO.OooO0Oo, oooO0OO.OooO0o0, oooO0OO.OooO0o, oooO0OO.OooO0oO, oooO0OO.OooO0oo));
            }
            return new OooO0O0(this.OooO00o, arrayList, this.OooO0o, this.OooO0oO);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO00o(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3) {
            return OooO0Oo(f, f2, f3, false, true);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0O0(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3) {
            return OooO0OO(f, f2, f3, false);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0OO(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, boolean z) {
            return OooO0Oo(f, f2, f3, z, false);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0Oo(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, boolean z, boolean z2) {
            float f4;
            float fAbs;
            float f5 = f3 / 2.0f;
            float f6 = f - f5;
            float f7 = f5 + f;
            float f8 = this.OooO0O0;
            if (f7 <= f8) {
                if (f6 < 0.0f) {
                    fAbs = Math.abs(f6 - Math.min(f6 + f3, 0.0f));
                } else {
                    f4 = 0.0f;
                }
                return OooO0o0(f, f2, f3, z, z2, f4);
            }
            fAbs = Math.abs(f7 - Math.max(f7 - f3, f8));
            f4 = fAbs;
            return OooO0o0(f, f2, f3, z, z2, f4);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0o(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, boolean z, boolean z2, float f4, float f5, float f6) {
            if (f3 <= 0.0f) {
                return this;
            }
            if (z2) {
                if (z) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i = this.OooO;
                if (i != -1 && i != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.OooO = this.OooO0OO.size();
            }
            OooO0OO oooO0OO = new OooO0OO(Float.MIN_VALUE, f, f2, f3, z2, f4, f5, f6);
            OooO0OO oooO0OO2 = this.OooO0Oo;
            if (z) {
                if (oooO0OO2 == null) {
                    this.OooO0Oo = oooO0OO;
                    this.OooO0o = this.OooO0OO.size();
                }
                if (this.OooO0oO != -1 && this.OooO0OO.size() - this.OooO0oO > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f3 != this.OooO0Oo.OooO0Oo) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.OooO0o0 = oooO0OO;
                this.OooO0oO = this.OooO0OO.size();
            } else {
                if (oooO0OO2 == null && oooO0OO.OooO0Oo < this.OooO0oo) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.OooO0o0 != null && oooO0OO.OooO0Oo > this.OooO0oo) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.OooO0oo = oooO0OO.OooO0Oo;
            this.OooO0OO.add(oooO0OO);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0o0(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, boolean z, boolean z2, float f4) {
            return OooO0o(f, f2, f3, z, z2, f4, 0.0f, 0.0f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0oO(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, int i) {
            return OooO0oo(f, f2, f3, i, false);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0049OooO0O0 OooO0oo(float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, float f3, int i, boolean z) {
            if (i > 0 && f3 > 0.0f) {
                for (int i2 = 0; i2 < i; i2++) {
                    OooO0OO((i2 * f3) + f, f2, f3, z);
                }
            }
            return this;
        }
    }

    public static final class OooO0OO {
        public final float OooO00o;
        public final float OooO0O0;
        public final float OooO0OO;
        public final float OooO0Oo;
        public final float OooO0o;
        public final boolean OooO0o0;
        public final float OooO0oO;
        public final float OooO0oo;

        public OooO0OO(float f, float f2, float f3, float f4) {
            this(f, f2, f3, f4, false, 0.0f, 0.0f, 0.0f);
        }

        public static OooO0OO OooO00o(OooO0OO oooO0OO, OooO0OO oooO0OO2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
            return new OooO0OO(C2399o00O0oOo.OooO00o(oooO0OO.OooO00o, oooO0OO2.OooO00o, f), C2399o00O0oOo.OooO00o(oooO0OO.OooO0O0, oooO0OO2.OooO0O0, f), C2399o00O0oOo.OooO00o(oooO0OO.OooO0OO, oooO0OO2.OooO0OO, f), C2399o00O0oOo.OooO00o(oooO0OO.OooO0Oo, oooO0OO2.OooO0Oo, f));
        }

        public OooO0OO(float f, float f2, float f3, float f4, boolean z, float f5, float f6, float f7) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
            this.OooO0Oo = f4;
            this.OooO0o0 = z;
            this.OooO0o = f5;
            this.OooO0oO = f6;
            this.OooO0oo = f7;
        }
    }

    public OooO0O0(float f, List<OooO0OO> list, int i, int i2) {
        this.OooO00o = f;
        this.OooO0O0 = Collections.unmodifiableList(list);
        this.OooO0OO = i;
        this.OooO0Oo = i2;
    }

    public static OooO0O0 OooOOO(OooO0O0 oooO0O0, float f) {
        C0049OooO0O0 c0049OooO0O0 = new C0049OooO0O0(oooO0O0.OooO0o(), f);
        float f2 = (f - oooO0O0.OooOO0().OooO0O0) - (oooO0O0.OooOO0().OooO0Oo / 2.0f);
        int size = oooO0O0.OooO0oO().size() - 1;
        while (size >= 0) {
            OooO0OO oooO0OO = oooO0O0.OooO0oO().get(size);
            c0049OooO0O0.OooO0Oo(f2 + (oooO0OO.OooO0Oo / 2.0f), oooO0OO.OooO0OO, oooO0OO.OooO0Oo, size >= oooO0O0.OooO0O0() && size <= oooO0O0.OooO(), oooO0OO.OooO0o0);
            f2 += oooO0OO.OooO0Oo;
            size--;
        }
        return c0049OooO0O0.OooO();
    }

    public static OooO0O0 OooOOO0(OooO0O0 oooO0O0, OooO0O0 oooO0O1, float f) {
        if (oooO0O0.OooO0o() != oooO0O1.OooO0o()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<OooO0OO> listOooO0oO = oooO0O0.OooO0oO();
        List<OooO0OO> listOooO0oO2 = oooO0O1.OooO0oO();
        if (listOooO0oO.size() != listOooO0oO2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < oooO0O0.OooO0oO().size(); i++) {
            arrayList.add(OooO0OO.OooO00o(listOooO0oO.get(i), listOooO0oO2.get(i), f));
        }
        return new OooO0O0(oooO0O0.OooO0o(), arrayList, C2399o00O0oOo.OooO0OO(oooO0O0.OooO0O0(), oooO0O1.OooO0O0(), f), C2399o00O0oOo.OooO0OO(oooO0O0.OooO(), oooO0O1.OooO(), f));
    }

    public int OooO() {
        return this.OooO0Oo;
    }

    public OooO0OO OooO00o() {
        return this.OooO0O0.get(this.OooO0OO);
    }

    public int OooO0O0() {
        return this.OooO0OO;
    }

    public OooO0OO OooO0OO() {
        return this.OooO0O0.get(0);
    }

    @InterfaceC0711Ka
    public OooO0OO OooO0Oo() {
        for (int i = 0; i < this.OooO0O0.size(); i++) {
            OooO0OO oooO0OO = this.OooO0O0.get(i);
            if (!oooO0OO.OooO0o0) {
                return oooO0OO;
            }
        }
        return null;
    }

    public float OooO0o() {
        return this.OooO00o;
    }

    public List<OooO0OO> OooO0o0() {
        return this.OooO0O0.subList(this.OooO0OO, this.OooO0Oo + 1);
    }

    public List<OooO0OO> OooO0oO() {
        return this.OooO0O0;
    }

    public OooO0OO OooO0oo() {
        return this.OooO0O0.get(this.OooO0Oo);
    }

    public OooO0OO OooOO0() {
        List<OooO0OO> list = this.OooO0O0;
        return list.get(list.size() - 1);
    }

    @InterfaceC0711Ka
    public OooO0OO OooOO0O() {
        for (int size = this.OooO0O0.size() - 1; size >= 0; size--) {
            OooO0OO oooO0OO = this.OooO0O0.get(size);
            if (!oooO0OO.OooO0o0) {
                return oooO0OO;
            }
        }
        return null;
    }

    public int OooOO0o() {
        Iterator<OooO0OO> it = this.OooO0O0.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().OooO0o0) {
                i++;
            }
        }
        return this.OooO0O0.size() - i;
    }
}
