package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.Hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0622Hg {

    @PH
    public static final Bitmap.Config OooO0o0 = Bitmap.Config.RGB_565;
    public final int OooO00o;
    public final int OooO0O0;
    public final Bitmap.Config OooO0OO;
    public final int OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.Hg$OooO00o */
    public static class OooO00o {
        public final int OooO00o;
        public final int OooO0O0;
        public Bitmap.Config OooO0OO;
        public int OooO0Oo;

        public OooO00o(int i) {
            this(i, i);
        }

        public C0622Hg OooO00o() {
            return new C0622Hg(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }

        public Bitmap.Config OooO0O0() {
            return this.OooO0OO;
        }

        public OooO00o OooO0OO(@InterfaceC0711Ka Bitmap.Config config) {
            this.OooO0OO = config;
            return this;
        }

        public OooO00o OooO0Oo(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("Weight must be > 0");
            }
            this.OooO0Oo = i;
            return this;
        }

        public OooO00o(int i, int i2) {
            this.OooO0Oo = 1;
            if (i <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i2 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }
    }

    public C0622Hg(int i, int i2, Bitmap.Config config, int i3) {
        this.OooO0OO = (Bitmap.Config) C1760hh.OooO0o(config, "Config must not be null");
        this.OooO00o = i;
        this.OooO0O0 = i2;
        this.OooO0Oo = i3;
    }

    public Bitmap.Config OooO00o() {
        return this.OooO0OO;
    }

    public int OooO0O0() {
        return this.OooO0O0;
    }

    public int OooO0OO() {
        return this.OooO0Oo;
    }

    public int OooO0Oo() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0622Hg)) {
            return false;
        }
        C0622Hg c0622Hg = (C0622Hg) obj;
        return this.OooO0O0 == c0622Hg.OooO0O0 && this.OooO00o == c0622Hg.OooO00o && this.OooO0Oo == c0622Hg.OooO0Oo && this.OooO0OO == c0622Hg.OooO0OO;
    }

    public int hashCode() {
        return (((((this.OooO00o * 31) + this.OooO0O0) * 31) + this.OooO0OO.hashCode()) * 31) + this.OooO0Oo;
    }

    public String toString() {
        return "PreFillSize{width=" + this.OooO00o + ", height=" + this.OooO0O0 + ", config=" + this.OooO0OO + ", weight=" + this.OooO0Oo + '}';
    }
}
