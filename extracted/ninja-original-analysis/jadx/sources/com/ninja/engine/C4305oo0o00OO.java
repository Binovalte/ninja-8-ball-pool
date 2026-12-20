package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.oo0o00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4305oo0o00OO implements EA<C4304oo0o00O0> {
    public final EA<Bitmap> OooO0OO;

    public C4305oo0o00OO(EA<Bitmap> ea) {
        this.OooO0OO = (EA) C1760hh.OooO0o0(ea);
    }

    @Override // com.ninja.engine.EA
    @InterfaceC1485da
    public InterfaceC5371vm<C4304oo0o00O0> OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC5371vm<C4304oo0o00O0> interfaceC5371vm, int i, int i2) {
        C4304oo0o00O0 c4304oo0o00O0 = interfaceC5371vm.get();
        InterfaceC5371vm<Bitmap> c2739o0OOOoO0 = new C2739o0OOOoO0(c4304oo0o00O0.OooO0oo(), com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo());
        InterfaceC5371vm<Bitmap> interfaceC5371vmOooO00o = this.OooO0OO.OooO00o(context, c2739o0OOOoO0, i, i2);
        if (!c2739o0OOOoO0.equals(interfaceC5371vmOooO00o)) {
            c2739o0OOOoO0.OooO00o();
        }
        c4304oo0o00O0.OooOOo(this.OooO0OO, interfaceC5371vmOooO00o.get());
        return interfaceC5371vm;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0OO.OooO0O0(messageDigest);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C4305oo0o00OO) {
            return this.OooO0OO.equals(((C4305oo0o00OO) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }
}
