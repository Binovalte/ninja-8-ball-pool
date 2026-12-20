package com.ninja.engine;

import android.app.Activity;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3691oOOo0o0 {

    @InterfaceC5439ww
    public final int OooO00o;

    @InterfaceC1485da
    public final C3687oOOo0Ooo.OooO0o OooO0O0;

    @InterfaceC1485da
    public final C3687oOOo0Ooo.InterfaceC3689OooO0o0 OooO0OO;

    @InterfaceC0711Ka
    public Integer OooO0Oo;
    public static final C3687oOOo0Ooo.OooO0o OooO0o0 = new OooO00o();
    public static final C3687oOOo0Ooo.InterfaceC3689OooO0o0 OooO0o = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0o0$OooO00o */
    public class OooO00o implements C3687oOOo0Ooo.OooO0o {
        @Override // com.ninja.engine.C3687oOOo0Ooo.OooO0o
        public boolean OooO00o(@InterfaceC1485da Activity activity, int i) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0o0$OooO0OO */
    public static class OooO0OO {

        @InterfaceC5439ww
        public int OooO00o;

        @InterfaceC1485da
        public C3687oOOo0Ooo.OooO0o OooO0O0 = C3691oOOo0o0.OooO0o0;

        @InterfaceC1485da
        public C3687oOOo0Ooo.InterfaceC3689OooO0o0 OooO0OO = C3691oOOo0o0.OooO0o;

        @InterfaceC0711Ka
        public Bitmap OooO0Oo;

        @InterfaceC0711Ka
        public Integer OooO0o0;

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0OO OooO(@InterfaceC1485da C3687oOOo0Ooo.InterfaceC3689OooO0o0 interfaceC3689OooO0o0) {
            this.OooO0OO = interfaceC3689OooO0o0;
            return this;
        }

        @InterfaceC1485da
        public C3691oOOo0o0 OooO0o() {
            return new C3691oOOo0o0(this, null);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0OO OooO0oO(@InterfaceC3158oO0000O int i) {
            this.OooO0Oo = null;
            this.OooO0o0 = Integer.valueOf(i);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0OO OooO0oo(@InterfaceC1485da Bitmap bitmap) {
            this.OooO0Oo = bitmap;
            this.OooO0o0 = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0OO OooOO0(@InterfaceC1485da C3687oOOo0Ooo.OooO0o oooO0o) {
            this.OooO0O0 = oooO0o;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0OO OooOO0O(@InterfaceC5439ww int i) {
            this.OooO00o = i;
            return this;
        }
    }

    public C3691oOOo0o0(OooO0OO oooO0OO) {
        Integer numValueOf;
        this.OooO00o = oooO0OO.OooO00o;
        this.OooO0O0 = oooO0OO.OooO0O0;
        this.OooO0OO = oooO0OO.OooO0OO;
        if (oooO0OO.OooO0o0 != null) {
            numValueOf = oooO0OO.OooO0o0;
        } else if (oooO0OO.OooO0Oo == null) {
            return;
        } else {
            numValueOf = Integer.valueOf(OooO0OO(oooO0OO.OooO0Oo));
        }
        this.OooO0Oo = numValueOf;
    }

    public static int OooO0OO(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return C0961Po.OooO00o(C1071Ti.OooO00o(iArr, 128)).get(0).intValue();
    }

    @InterfaceC0711Ka
    public Integer OooO0Oo() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public C3687oOOo0Ooo.OooO0o OooO0o() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public C3687oOOo0Ooo.InterfaceC3689OooO0o0 OooO0o0() {
        return this.OooO0OO;
    }

    @InterfaceC5439ww
    public int OooO0oO() {
        return this.OooO00o;
    }

    public /* synthetic */ C3691oOOo0o0(OooO0OO oooO0OO, OooO00o oooO00o) {
        this(oooO0OO);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0o0$OooO0O0 */
    public class OooO0O0 implements C3687oOOo0Ooo.InterfaceC3689OooO0o0 {
        @Override // com.ninja.engine.C3687oOOo0Ooo.InterfaceC3689OooO0o0
        public void OooO00o(@InterfaceC1485da Activity activity) {
        }
    }
}
