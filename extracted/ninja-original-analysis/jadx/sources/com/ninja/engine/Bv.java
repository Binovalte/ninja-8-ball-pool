package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Bv implements InterfaceC0478Bm<InputStream, Bitmap> {
    public final C3587oOOOO OooO00o;
    public final InterfaceC2573o00oooOO OooO0O0;

    public static class OooO00o implements C3587oOOOO.OooO0O0 {
        public final C1634fl OooO00o;
        public final C3853oOoOOo0O OooO0O0;

        public OooO00o(C1634fl c1634fl, C3853oOoOOo0O c3853oOoOOo0O) {
            this.OooO00o = c1634fl;
            this.OooO0O0 = c3853oOoOOo0O;
        }

        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO00o() {
            this.OooO00o.OooO0O0();
        }

        @Override // com.ninja.engine.C3587oOOOO.OooO0O0
        public void OooO0O0(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Bitmap bitmap) throws IOException {
            IOException iOExceptionOooO0O0 = this.OooO0O0.OooO0O0();
            if (iOExceptionOooO0O0 != null) {
                if (bitmap == null) {
                    throw iOExceptionOooO0O0;
                }
                interfaceC2734o0OOOo0.OooO0Oo(bitmap);
                throw iOExceptionOooO0O0;
            }
        }
    }

    public Bv(C3587oOOOO c3587oOOOO, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = c3587oOOOO;
        this.OooO0O0 = interfaceC2573o00oooOO;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        C1634fl c1634fl;
        boolean z;
        if (inputStream instanceof C1634fl) {
            c1634fl = (C1634fl) inputStream;
            z = false;
        } else {
            c1634fl = new C1634fl(inputStream, this.OooO0O0);
            z = true;
        }
        C3853oOoOOo0O c3853oOoOOo0OOooO0OO = C3853oOoOOo0O.OooO0OO(c1634fl);
        try {
            return this.OooO00o.OooO0oO(new R0(c3853oOoOOo0OOooO0OO), i, i2, c0466Bc, new OooO00o(c1634fl, c3853oOoOOo0OOooO0OO));
        } finally {
            c3853oOoOOo0OOooO0OO.OooO0Oo();
            if (z) {
                c1634fl.OooO0OO();
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO00o.OooOOoo(inputStream);
    }
}
