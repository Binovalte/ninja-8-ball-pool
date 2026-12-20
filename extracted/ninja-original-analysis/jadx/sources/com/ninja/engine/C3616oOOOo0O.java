package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.oOOOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3616oOOOo0O implements EA<Drawable> {
    public final EA<Bitmap> OooO0OO;
    public final boolean OooO0Oo;

    public C3616oOOOo0O(EA<Bitmap> ea, boolean z) {
        this.OooO0OO = ea;
        this.OooO0Oo = z;
    }

    @Override // com.ninja.engine.EA
    @InterfaceC1485da
    public InterfaceC5371vm<Drawable> OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC5371vm<Drawable> interfaceC5371vm, int i, int i2) {
        InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0OooO0oo = com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo();
        Drawable drawable = interfaceC5371vm.get();
        InterfaceC5371vm<Bitmap> interfaceC5371vmOooO00o = C3611oOOOo0.OooO00o(interfaceC2734o0OOOo0OooO0oo, drawable, i, i2);
        if (interfaceC5371vmOooO00o != null) {
            InterfaceC5371vm<Bitmap> interfaceC5371vmOooO00o2 = this.OooO0OO.OooO00o(context, interfaceC5371vmOooO00o, i, i2);
            if (!interfaceC5371vmOooO00o2.equals(interfaceC5371vmOooO00o)) {
                return OooO0Oo(context, interfaceC5371vmOooO00o2);
            }
            interfaceC5371vmOooO00o2.OooO00o();
            return interfaceC5371vm;
        }
        if (!this.OooO0Oo) {
            return interfaceC5371vm;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0OO.OooO0O0(messageDigest);
    }

    public final InterfaceC5371vm<Drawable> OooO0Oo(Context context, InterfaceC5371vm<Bitmap> interfaceC5371vm) {
        return O00O0O0O.OooO0oO(context.getResources(), interfaceC5371vm);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C3616oOOOo0O) {
            return this.OooO0OO.equals(((C3616oOOOo0O) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public EA<BitmapDrawable> OooO0OO() {
        return this;
    }
}
