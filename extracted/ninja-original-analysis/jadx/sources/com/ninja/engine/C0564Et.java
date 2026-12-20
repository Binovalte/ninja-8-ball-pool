package com.ninja.engine;

import android.graphics.Bitmap;
import java.util.NavigableMap;

/* JADX INFO: renamed from: com.ninja.engine.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
public final class C0564Et implements P {
    public static final int OooO0Oo = 8;
    public final OooO0O0 OooO00o = new OooO0O0();
    public final C4707ooo0oooO<OooO00o, Bitmap> OooO0O0 = new C4707ooo0oooO<>();
    public final NavigableMap<Integer, Integer> OooO0OO = new C5424wh();

    /* JADX INFO: renamed from: com.ninja.engine.Et$OooO00o */
    @PH
    public static final class OooO00o implements InterfaceC5365vg {
        public final OooO0O0 OooO00o;
        public int OooO0O0;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC5365vg
        public void OooO00o() {
            this.OooO00o.OooO0OO(this);
        }

        public void OooO0O0(int i) {
            this.OooO0O0 = i;
        }

        public boolean equals(Object obj) {
            return (obj instanceof OooO00o) && this.OooO0O0 == ((OooO00o) obj).OooO0O0;
        }

        public int hashCode() {
            return this.OooO0O0;
        }

        public String toString() {
            return C0564Et.OooO0oO(this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Et$OooO0O0 */
    @PH
    public static class OooO0O0 extends AbstractC4374oo0ooO<OooO00o> {
        @Override // com.ninja.engine.AbstractC4374oo0ooO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public OooO00o OooO00o() {
            return new OooO00o(this);
        }

        public OooO00o OooO0o0(int i) {
            OooO00o oooO00o = (OooO00o) super.OooO0O0();
            oooO00o.OooO0O0(i);
            return oooO00o;
        }
    }

    public static String OooO0oO(int i) {
        return "[" + i + "]";
    }

    private static String OooO0oo(Bitmap bitmap) {
        return OooO0oO(C1465dF.OooO(bitmap));
    }

    @Override // com.ninja.engine.P
    public String OooO00o(int i, int i2, Bitmap.Config config) {
        return OooO0oO(C1465dF.OooO0oo(i, i2, config));
    }

    @Override // com.ninja.engine.P
    public int OooO0O0(Bitmap bitmap) {
        return C1465dF.OooO(bitmap);
    }

    @Override // com.ninja.engine.P
    public String OooO0OO(Bitmap bitmap) {
        return OooO0oo(bitmap);
    }

    @Override // com.ninja.engine.P
    public void OooO0Oo(Bitmap bitmap) {
        OooO00o oooO00oOooO0o0 = this.OooO00o.OooO0o0(C1465dF.OooO(bitmap));
        this.OooO0O0.OooO0Oo(oooO00oOooO0o0, bitmap);
        Integer num = this.OooO0OO.get(Integer.valueOf(oooO00oOooO0o0.OooO0O0));
        this.OooO0OO.put(Integer.valueOf(oooO00oOooO0o0.OooO0O0), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.ninja.engine.P
    @InterfaceC0711Ka
    public Bitmap OooO0o(int i, int i2, Bitmap.Config config) {
        int iOooO0oo = C1465dF.OooO0oo(i, i2, config);
        OooO00o oooO00oOooO0o0 = this.OooO00o.OooO0o0(iOooO0oo);
        Integer numCeilingKey = this.OooO0OO.ceilingKey(Integer.valueOf(iOooO0oo));
        if (numCeilingKey != null && numCeilingKey.intValue() != iOooO0oo && numCeilingKey.intValue() <= iOooO0oo * 8) {
            this.OooO00o.OooO0OO(oooO00oOooO0o0);
            oooO00oOooO0o0 = this.OooO00o.OooO0o0(numCeilingKey.intValue());
        }
        Bitmap bitmapOooO00o = this.OooO0O0.OooO00o(oooO00oOooO0o0);
        if (bitmapOooO00o != null) {
            bitmapOooO00o.reconfigure(i, i2, config);
            OooO0o0(numCeilingKey);
        }
        return bitmapOooO00o;
    }

    public final void OooO0o0(Integer num) {
        Integer num2 = this.OooO0OO.get(num);
        if (num2.intValue() == 1) {
            this.OooO0OO.remove(num);
        } else {
            this.OooO0OO.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.ninja.engine.P
    @InterfaceC0711Ka
    public Bitmap removeLast() {
        Bitmap bitmapOooO0o = this.OooO0O0.OooO0o();
        if (bitmapOooO0o != null) {
            OooO0o0(Integer.valueOf(C1465dF.OooO(bitmapOooO0o)));
        }
        return bitmapOooO0o;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.OooO0O0 + "\n  SortedSizes" + this.OooO0OO;
    }
}
