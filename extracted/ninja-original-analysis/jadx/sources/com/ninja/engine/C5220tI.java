package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.tI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5220tI {
    public static final C5220tI OooO0OO = new OooO0O0().OooO().OooO0OO();
    public static final C5220tI OooO0Oo = new OooO0O0().OooO0o0().OooO0OO();
    public static final C5220tI OooO0o0 = new OooO0O0().OooO0Oo().OooO0OO();
    public OooO0OO OooO00o;
    public int OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.tI$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0OO OooO00o;
        public int OooO0O0;

        public OooO0O0 OooO() {
            this.OooO00o = OooO0OO.CACHE_NONE;
            return this;
        }

        public C5220tI OooO0OO() {
            return new C5220tI(this);
        }

        public OooO0O0 OooO0Oo() {
            this.OooO00o = OooO0OO.CACHE_ALL;
            return this;
        }

        public OooO0O0 OooO0o(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
            return this;
        }

        public OooO0O0 OooO0o0() {
            this.OooO00o = OooO0OO.CACHE_AUTO;
            return this;
        }

        public OooO0O0 OooO0oO() {
            this.OooO00o = OooO0OO.CACHE_LIMITED;
            return this;
        }

        public OooO0O0 OooO0oo(int i) {
            OooO0OO oooO0OO;
            this.OooO0O0 = i;
            if (i == 0) {
                oooO0OO = OooO0OO.CACHE_NONE;
            } else {
                oooO0OO = i == Integer.MAX_VALUE ? OooO0OO.CACHE_ALL : OooO0OO.CACHE_LIMITED;
            }
            this.OooO00o = oooO0OO;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.tI$OooO0OO */
    public enum OooO0OO {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    public C5220tI(OooO0O0 oooO0O0) {
        this.OooO00o = oooO0O0.OooO00o;
        this.OooO0O0 = oooO0O0.OooO0O0;
    }

    public boolean OooO00o() {
        return this.OooO00o == OooO0OO.CACHE_ALL;
    }

    public boolean OooO0O0() {
        return this.OooO00o == OooO0OO.CACHE_AUTO;
    }

    public OooO0OO OooO0OO() {
        return this.OooO00o;
    }

    public int OooO0Oo() {
        return this.OooO0O0;
    }

    public boolean OooO0o0() {
        return this.OooO00o == OooO0OO.CACHE_NONE;
    }
}
