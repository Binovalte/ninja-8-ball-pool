package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C2727o0OOOO0o implements EA<BitmapDrawable> {
    public final EA<Drawable> OooO0OO;

    public C2727o0OOOO0o(EA<Bitmap> ea) {
        this.OooO0OO = (EA) C1760hh.OooO0o0(new C3616oOOOo0O(ea, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC5371vm<BitmapDrawable> OooO0OO(InterfaceC5371vm<Drawable> interfaceC5371vm) {
        if (interfaceC5371vm.get() instanceof BitmapDrawable) {
            return interfaceC5371vm;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + interfaceC5371vm.get());
    }

    @Override // com.ninja.engine.EA
    @InterfaceC1485da
    public InterfaceC5371vm<BitmapDrawable> OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC5371vm<BitmapDrawable> interfaceC5371vm, int i, int i2) {
        return OooO0OO(this.OooO0OO.OooO00o(context, OooO0Oo(interfaceC5371vm), i, i2));
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0OO.OooO0O0(messageDigest);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C2727o0OOOO0o) {
            return this.OooO0OO.equals(((C2727o0OOOO0o) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public static InterfaceC5371vm<Drawable> OooO0Oo(InterfaceC5371vm<BitmapDrawable> interfaceC5371vm) {
        return interfaceC5371vm;
    }
}
