package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.iE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1804iE implements InterfaceC0478Bm<Bitmap, Bitmap> {
    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da Bitmap bitmap, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new OooO00o(bitmap);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da Bitmap bitmap, @InterfaceC1485da C0466Bc c0466Bc) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.iE$OooO00o */
    public static final class OooO00o implements InterfaceC5371vm<Bitmap> {
        public final Bitmap OooOOoo;

        public OooO00o(@InterfaceC1485da Bitmap bitmap) {
            this.OooOOoo = bitmap;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        public int OooO0O0() {
            return C1465dF.OooO(this.OooOOoo);
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        @InterfaceC1485da
        public Class<Bitmap> OooO0OO() {
            return Bitmap.class;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC5371vm
        public void OooO00o() {
        }
    }
}
