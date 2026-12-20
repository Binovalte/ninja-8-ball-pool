package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3591oOOOO0Oo {
    public static final boolean OooO;
    public static final AbstractC3591oOOOO0Oo OooO00o = new OooO00o();
    public static final AbstractC3591oOOOO0Oo OooO0O0 = new OooO0O0();
    public static final AbstractC3591oOOOO0Oo OooO0OO = new C3593OooO0o0();
    public static final AbstractC3591oOOOO0Oo OooO0Oo = new OooO0OO();
    public static final AbstractC3591oOOOO0Oo OooO0o;
    public static final AbstractC3591oOOOO0Oo OooO0o0;
    public static final AbstractC3591oOOOO0Oo OooO0oO;
    public static final C5293uc<AbstractC3591oOOOO0Oo> OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO00o */
    public static class OooO00o extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return EnumC3594OooO0oO.QUALITY;
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            int iMin = Math.min(i2 / i4, i / i3);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0O0 */
    public static class OooO0O0 extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return EnumC3594OooO0oO.MEMORY;
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0OO */
    public static class OooO0OO extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return OooO0O0(i, i2, i3, i4) == 1.0f ? EnumC3594OooO0oO.QUALITY : AbstractC3591oOOOO0Oo.OooO0OO.OooO00o(i, i2, i3, i4);
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, AbstractC3591oOOOO0Oo.OooO0OO.OooO0O0(i, i2, i3, i4));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0Oo, reason: case insensitive filesystem */
    public static class C3592OooO0Oo extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return EnumC3594OooO0oO.QUALITY;
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0o */
    public static class OooO0o extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return EnumC3594OooO0oO.QUALITY;
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0o0, reason: case insensitive filesystem */
    public static class C3593OooO0o0 extends AbstractC3591oOOOO0Oo {
        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4) {
            return AbstractC3591oOOOO0Oo.OooO ? EnumC3594OooO0oO.QUALITY : EnumC3594OooO0oO.MEMORY;
        }

        @Override // com.ninja.engine.AbstractC3591oOOOO0Oo
        public float OooO0O0(int i, int i2, int i3, int i4) {
            if (AbstractC3591oOOOO0Oo.OooO) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOO0Oo$OooO0oO, reason: case insensitive filesystem */
    public enum EnumC3594OooO0oO {
        MEMORY,
        QUALITY
    }

    static {
        C3592OooO0Oo c3592OooO0Oo = new C3592OooO0Oo();
        OooO0o0 = c3592OooO0Oo;
        OooO0o = new OooO0o();
        OooO0oO = c3592OooO0Oo;
        OooO0oo = C5293uc.OooO0oO("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c3592OooO0Oo);
        OooO = true;
    }

    public abstract EnumC3594OooO0oO OooO00o(int i, int i2, int i3, int i4);

    public abstract float OooO0O0(int i, int i2, int i3, int i4);
}
