package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.o0O00o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2619o0O00o0O implements P {
    public final OooO0O0 OooO00o = new OooO0O0();
    public final C4707ooo0oooO<OooO00o, Bitmap> OooO0O0 = new C4707ooo0oooO<>();

    /* JADX INFO: renamed from: com.ninja.engine.o0O00o0O$OooO00o */
    @PH
    public static class OooO00o implements InterfaceC5365vg {
        public final OooO0O0 OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public Bitmap.Config OooO0Oo;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC5365vg
        public void OooO00o() {
            this.OooO00o.OooO0OO(this);
        }

        public void OooO0O0(int i, int i2, Bitmap.Config config) {
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return this.OooO0O0 == oooO00o.OooO0O0 && this.OooO0OO == oooO00o.OooO0OO && this.OooO0Oo == oooO00o.OooO0Oo;
        }

        public int hashCode() {
            int i = ((this.OooO0O0 * 31) + this.OooO0OO) * 31;
            Bitmap.Config config = this.OooO0Oo;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C2619o0O00o0O.OooO0o0(this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00o0O$OooO0O0 */
    @PH
    public static class OooO0O0 extends AbstractC4374oo0ooO<OooO00o> {
        @Override // com.ninja.engine.AbstractC4374oo0ooO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public OooO00o OooO00o() {
            return new OooO00o(this);
        }

        public OooO00o OooO0o0(int i, int i2, Bitmap.Config config) {
            OooO00o oooO00oOooO0O0 = OooO0O0();
            oooO00oOooO0O0.OooO0O0(i, i2, config);
            return oooO00oOooO0O0;
        }
    }

    public static String OooO0o0(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    public static String OooO0oO(Bitmap bitmap) {
        return OooO0o0(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.ninja.engine.P
    public String OooO00o(int i, int i2, Bitmap.Config config) {
        return OooO0o0(i, i2, config);
    }

    @Override // com.ninja.engine.P
    public int OooO0O0(Bitmap bitmap) {
        return C1465dF.OooO(bitmap);
    }

    @Override // com.ninja.engine.P
    public String OooO0OO(Bitmap bitmap) {
        return OooO0oO(bitmap);
    }

    @Override // com.ninja.engine.P
    public void OooO0Oo(Bitmap bitmap) {
        this.OooO0O0.OooO0Oo(this.OooO00o.OooO0o0(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.ninja.engine.P
    public Bitmap OooO0o(int i, int i2, Bitmap.Config config) {
        return this.OooO0O0.OooO00o(this.OooO00o.OooO0o0(i, i2, config));
    }

    @Override // com.ninja.engine.P
    public Bitmap removeLast() {
        return this.OooO0O0.OooO0o();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.OooO0O0;
    }
}
